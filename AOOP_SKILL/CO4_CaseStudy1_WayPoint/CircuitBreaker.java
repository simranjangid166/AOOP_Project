
public class CircuitBreaker {

    enum State {
        CLOSED,
        OPEN,
        HALF_OPEN
    }

    private State state = State.CLOSED;
    private int failureCount = 0;

    private final int failureThreshold = 3;
    private final long waitTime = 10000;

    private long openTime = 0;

    public synchronized boolean allowRequest() {

        if (state == State.OPEN) {

            if (System.currentTimeMillis() - openTime
                    >= waitTime) {

                state = State.HALF_OPEN;

                System.out.println(
                        "Circuit Breaker: HALF_OPEN");

                return true;
            }

            System.out.println(
                    "Request blocked. Circuit is OPEN.");

            return false;
        }

        if (state == State.HALF_OPEN) {
            return false;
        }

        return true;
    }

    public synchronized void recordFailure() {

        failureCount++;

        if (state == State.HALF_OPEN ||
                failureCount >= failureThreshold) {

            state = State.OPEN;
            openTime = System.currentTimeMillis();

            System.out.println(
                    "Circuit Breaker: OPEN");
        }
    }

    public synchronized void recordSuccess() {

        failureCount = 0;

        if (state == State.HALF_OPEN) {
            state = State.CLOSED;

            System.out.println(
                    "Circuit Breaker: CLOSED");
        }
    }

    public State getState() {
        return state;
    }
}
