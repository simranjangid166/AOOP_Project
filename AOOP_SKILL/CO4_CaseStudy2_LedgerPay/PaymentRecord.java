public class PaymentRecord {
    private final String idempotencyKey;
    private final String businessKey;
    private final long amount;
    private PaymentState state;
    private int version;

    public PaymentRecord(String idempotencyKey, String businessKey, long amount) {
        this.idempotencyKey = idempotencyKey;
        this.businessKey = businessKey;
        this.amount = amount;
        this.state = PaymentState.PENDING;
        this.version = 0;
    }

    public String getIdempotencyKey() {
        return idempotencyKey;
    }

    public String getBusinessKey() {
        return businessKey;
    }

    public long getAmount() {
        return amount;
    }

    public synchronized PaymentState getState() {
        return state;
    }

    public synchronized int getVersion() {
        return version;
    }

    // Optimistic concurrency: update only when the expected version matches.
    public synchronized boolean updateState(int expectedVersion, PaymentState newState) {
        if (version != expectedVersion) {
            return false;
        }

        if (state == PaymentState.CHARGED && newState != PaymentState.CHARGED) {
            return false;
        }

        state = newState;
        version++;
        return true;
    }

    // State-machine guard: a CHARGED payment cannot be charged again.
    public synchronized boolean canCharge() {
        return state == PaymentState.PENDING || state == PaymentState.UNKNOWN;
    }
}
