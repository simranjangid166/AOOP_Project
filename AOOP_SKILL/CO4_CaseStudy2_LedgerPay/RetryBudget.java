import java.util.concurrent.atomic.AtomicInteger;

public class RetryBudget {
    private final AtomicInteger tokens = new AtomicInteger(100);

    public boolean tryConsumeRetry() {
        while (true) {
            int current = tokens.get();

            if (current < 20) {
                return false;
            }

            if (tokens.compareAndSet(current, current - 5)) {
                return true;
            }
        }
    }

    public void recordSuccess() {
        tokens.updateAndGet(current -> Math.min(100, current + 1));
    }

    public int getTokens() {
        return tokens.get();
    }
}
