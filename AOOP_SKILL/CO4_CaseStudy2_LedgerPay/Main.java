import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

public class Main {
    public static void main(String[] args) {
        RetryBudget budget = new RetryBudget();
        CircuitBreaker breaker = new CircuitBreaker(5, 10_000);
        LedgerPayService service = new LedgerPayService(budget, breaker);

        System.out.println("=== LedgerPay Case Study 2 ===");

        // Demonstrate a successful payment after two temporary network failures.
        AtomicInteger calls = new AtomicInteger();

        ChargeOperation demoBank = (key, amount) -> {
            int attempt = calls.incrementAndGet();
            System.out.println("Bank attempt " + attempt + " using key " + key);

            if (attempt <= 2) {
                throw new IOException("Simulated temporary network failure");
            }

            System.out.println("Bank accepted payment of Rs." + amount);
        };

        try {
            PaymentRecord payment = service.chargeWithRetry(
                    "IDEMP-1001",
                    "ORDER-1001",
                    500,
                    demoBank
            );

            System.out.println("Final payment state: " + payment.getState());
            System.out.println("Retry tokens remaining: " + budget.getTokens());

            // Repeat the same request. It must not charge again.
            PaymentRecord duplicate = service.chargeWithRetry(
                    "IDEMP-1001",
                    "ORDER-1001",
                    500,
                    demoBank
            );

            System.out.println("Repeated request state: " + duplicate.getState());
            System.out.println("Total bank calls: " + calls.get());

        } catch (IOException | InterruptedException exception) {
            System.out.println("Payment could not be confirmed: " + exception.getMessage());
            Thread.currentThread().interrupt();
        }

        // Show the retry-budget limit with a fresh budget.
        RetryBudget testBudget = new RetryBudget();
        int allowedRetries = 0;

        while (testBudget.tryConsumeRetry()) {
            allowedRetries++;
        }

        System.out.println("Additional retries allowed from 100 tokens: " + allowedRetries);
        System.out.println("Tokens left after retry consumption: " + testBudget.getTokens());

        // Show deterministic chaos fault categories.
        ChaosTest chaos = new ChaosTest(42);
        int[] counts = new int[4];

        for (int i = 0; i < 10_000; i++) {
            counts[chaos.chooseFault().ordinal()]++;
        }

        System.out.println("Chaos test distribution over 10,000 requests:");
        System.out.println("No injected fault: " + counts[0]);
        System.out.println("HTTP 503: " + counts[1]);
        System.out.println("Slow response: " + counts[2]);
        System.out.println("TCP reset: " + counts[3]);

        System.out.println("Happy-path latency 200ms -> 208ms passes: "
                + ChaosTest.latencyIncreaseBelowFivePercent(200, 208));
    }
}
