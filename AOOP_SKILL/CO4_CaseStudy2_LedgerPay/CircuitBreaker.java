public class CircuitBreaker {
    public enum State {
        CLOSED,
        OPEN,
        HALF_OPEN
    }

    private final int failureThreshold;
    private final long openDurationMillis;
    private int consecutiveFailures;
    private long openedAt;
    private State state = State.CLOSED;
    private boolean halfOpenProbeInProgress;

    public CircuitBreaker(int failureThreshold, long openDurationMillis) {
        this.failureThreshold = failureThreshold;
        this.openDurationMillis = openDurationMillis;
    }

    public synchronized boolean allowRequest() {
        if (state == State.OPEN) {
            if (System.currentTimeMillis() - openedAt < openDurationMillis) {
                return false;
            }

            state = State.HALF_OPEN;
            halfOpenProbeInProgress = false;
        }

        if (state == State.HALF_OPEN) {
            if (halfOpenProbeInProgress) {
                return false;
            }

            halfOpenProbeInProgress = true;
        }

        return true;
    }

    public synchronized void recordSuccess() {
        consecutiveFailures = 0;
        state = State.CLOSED;
        halfOpenProbeInProgress = false;
    }

    public synchronized void recordFailure() {
        if (state == State.HALF_OPEN || ++consecutiveFailures >= failureThreshold) {
            state = State.OPEN;
            openedAt = System.currentTimeMillis();
            halfOpenProbeInProgress = false;
        }
    }

    public synchronized State getState() {
        return state;
    }
}
