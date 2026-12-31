import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;

public class LedgerPayService {
    private final RetryBudget retryBudget;
    private final CircuitBreaker circuitBreaker;

    // Idempotency-key store: repeated requests return the existing payment record.
    private final Map<String, PaymentRecord> paymentsByIdempotencyKey = new ConcurrentHashMap<>();

    // Unique business-key store: one payment record per business transaction.
    private final Map<String, PaymentRecord> paymentsByBusinessKey = new ConcurrentHashMap<>();

    public LedgerPayService(RetryBudget retryBudget, CircuitBreaker circuitBreaker) {
        this.retryBudget = retryBudget;
        this.circuitBreaker = circuitBreaker;
    }

    public PaymentRecord createOrGetPayment(String idempotencyKey, String businessKey, long amount) {
        if (idempotencyKey == null || idempotencyKey.isBlank()
                || businessKey == null || businessKey.isBlank() || amount <= 0) {
            throw new IllegalArgumentException("Invalid payment details");
        }

        PaymentRecord existing = paymentsByIdempotencyKey.get(idempotencyKey);
        if (existing != null) {
            return existing;
        }

        PaymentRecord newRecord = new PaymentRecord(idempotencyKey, businessKey, amount);
        PaymentRecord businessExisting = paymentsByBusinessKey.putIfAbsent(businessKey, newRecord);

        if (businessExisting != null) {
            if (businessExisting.getAmount() != amount) {
                throw new IllegalStateException("Business key already exists with a different amount");
            }
            paymentsByIdempotencyKey.putIfAbsent(idempotencyKey, businessExisting);
            return businessExisting;
        }

        paymentsByIdempotencyKey.putIfAbsent(idempotencyKey, newRecord);
        return newRecord;
    }

    public PaymentRecord chargeWithRetry(
            String idempotencyKey,
            String businessKey,
            long amount,
            ChargeOperation operation
    ) throws IOException, InterruptedException {

        PaymentRecord payment = createOrGetPayment(idempotencyKey, businessKey, amount);

        if (payment.getState() == PaymentState.CHARGED) {
            System.out.println("Duplicate request detected. Returning existing CHARGED payment.");
            return payment;
        }

        if (!payment.canCharge()) {
            throw new IllegalStateException("Payment is not in a chargeable state: " + payment.getState());
        }

        IOException lastException = null;

        // Four total attempts means at most three retries.
        for (int attempt = 1; attempt <= 4; attempt++) {
            if (!circuitBreaker.allowRequest()) {
                throw new IOException("Circuit breaker is OPEN. Bank call blocked.");
            }

            try {
                // The same idempotency key is used on every attempt.
                operation.charge(idempotencyKey, amount);

                int currentVersion = payment.getVersion();
                if (!payment.updateState(currentVersion, PaymentState.CHARGED)
                        && payment.getState() != PaymentState.CHARGED) {
                    throw new IllegalStateException("Could not update payment state");
                }

                circuitBreaker.recordSuccess();
                retryBudget.recordSuccess();
                return payment;

            } catch (IOException exception) {
                lastException = exception;
                circuitBreaker.recordFailure();

                if (attempt == 4) {
                    payment.updateState(payment.getVersion(), PaymentState.UNKNOWN);
                    throw exception;
                }

                if (!retryBudget.tryConsumeRetry()) {
                    payment.updateState(payment.getVersion(), PaymentState.UNKNOWN);
                    throw exception;
                }

                // Full jitter: random delay from 0 up to the exponential ceiling.
                long ceiling = Math.min(2000L, 100L * (1L << (attempt - 1)));
                long delay = ThreadLocalRandom.current().nextLong(ceiling + 1);
                Thread.sleep(delay);
            }
        }

        throw lastException;
    }

    public Map<String, PaymentRecord> getPaymentsByBusinessKey() {
        return paymentsByBusinessKey;
    }

    // Simple reconciliation hook. In production, bank settlement data/API is the source of truth.
    public void reconcile(String businessKey, boolean bankConfirmsCharge) {
        PaymentRecord payment = paymentsByBusinessKey.get(businessKey);
        if (payment == null) {
            return;
        }

        PaymentState target = bankConfirmsCharge ? PaymentState.CHARGED : PaymentState.FAILED;
        payment.updateState(payment.getVersion(), target);
    }
}
