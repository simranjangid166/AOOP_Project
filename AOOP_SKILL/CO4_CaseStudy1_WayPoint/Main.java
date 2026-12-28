
public class Main {

    public static void main(String[] args) {

        System.out.println("===== WAYPOINT PARKING SYSTEM =====");

        // Simulated UPI bank
        PaymentService.UpiGateway bank =
                new PaymentService.UpiGateway() {

            int attempts = 0;

            @Override
            public boolean pay(
                    double amount, String idempotencyKey) {

                attempts++;

                System.out.println(
                        "UPI attempt: " + attempts);

                System.out.println(
                        "Idempotency Key: " + idempotencyKey);

                if (attempts < 3) {
                    throw new PaymentService
                            .UpiTimeoutException(
                                    "Bank timeout");
                }

                return true;
            }
        };

        PaymentService service =
                new PaymentService(bank);

        // Test 1: Successful payment after retries
        System.out.println("\n--- TEST 1 ---");

        Result<String, PaymentFailure> result =
                service.settleExit(
                        "TICKET101", 500, 100);

        if (result instanceof Success<?, ?> success) {
            System.out.println(success.value());
        } else if (result instanceof Failure<?, ?> failure) {
            System.out.println(failure.error());
        }

        // Test 2: Insufficient balance
        System.out.println("\n--- TEST 2 ---");

        Result<String, PaymentFailure> result2 =
                service.settleExit(
                        "TICKET102", 50, 100);

        if (result2 instanceof Failure<?, ?> failure) {
            System.out.println(failure.error());
        }

        // Test 3: Null ticket ID
        System.out.println("\n--- TEST 3 ---");

        try {
            service.settleExit(null, 500, 100);
        } catch (IllegalArgumentException e) {
            System.out.println(
                    "Exception: " + e.getMessage());
        }

        // Test 4: Circuit Breaker
        System.out.println("\n--- TEST 4 ---");

        CircuitBreaker breaker = new CircuitBreaker();

        breaker.recordFailure();
        breaker.recordFailure();
        breaker.recordFailure();

        System.out.println(
                "Current state: " + breaker.getState());

        breaker.allowRequest();

        System.out.println(
                "Final state: " + breaker.getState());

        System.out.println("\n===== TESTING COMPLETE =====");
    }
}
