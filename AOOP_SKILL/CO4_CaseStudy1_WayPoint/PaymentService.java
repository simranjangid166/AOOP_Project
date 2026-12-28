
import java.util.concurrent.ThreadLocalRandom;

public class PaymentService {

    public interface UpiGateway {
        boolean pay(double amount, String idempotencyKey)
                throws UpiTimeoutException;
    }

    public static class UpiTimeoutException
            extends RuntimeException {

        public UpiTimeoutException(String message) {
            super(message);
        }
    }

    private final UpiGateway gateway;

    public PaymentService(UpiGateway gateway) {
        this.gateway = gateway;
    }

    public static long computeBackoffWithJitter(
            int attempt, long baseDelay, long maxDelay) {

        long exponentialDelay =
                baseDelay * (1L << attempt);

        long cappedDelay =
                Math.min(exponentialDelay, maxDelay);

        return ThreadLocalRandom.current()
                .nextLong(cappedDelay + 1);
    }

    public Result<String, PaymentFailure> settleExit(
            String ticketId, double balance, double fee) {

        if (ticketId == null || ticketId.isBlank()) {
            throw new IllegalArgumentException(
                    "Ticket ID cannot be null or empty");
        }

        if (balance < fee) {
            return new Failure<>(
                    new InsufficientBalance(
                            "Insufficient wallet balance"));
        }

        String idempotencyKey = ticketId + "_PAYMENT";

        for (int attempt = 0; attempt < 3; attempt++) {

            try {
                boolean paid = gateway.pay(
                        fee, idempotencyKey);

                if (paid) {
                    return new Success<>(
                            "Payment successful");
                }

            } catch (UpiTimeoutException e) {
                System.out.println(
                        "UPI timeout. Attempt: " + (attempt + 1));
            }

            if (attempt < 2) {
                long delay = computeBackoffWithJitter(
                        attempt, 100, 800);

                try {
                    Thread.sleep(delay);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();

                    return new Failure<>(
                            new UpiUnavailable(
                                    "Payment retry interrupted"));
                }
            }
        }

        return new Failure<>(
                new UpiUnavailable(
                        "UPI unavailable after three attempts"));
    }
}
