public class PaymentContractTest {

    public static void runContractTest(PaymentProcessor processor) {

        System.out.println("\nTesting: "
                + processor.getClass().getSimpleName());

        try {
            boolean result = processor.processPayment(1000);

            if (result) {
                System.out.println("Valid payment test: PASSED");
            } else {
                System.out.println("Valid payment test: FAILED");
            }

        } catch (Exception e) {
            System.out.println("Valid payment test: FAILED");
            System.out.println(e.getMessage());
        }

        try {
            processor.processPayment(0);
            System.out.println("Zero payment test: FAILED");

        } catch (IllegalArgumentException e) {
            System.out.println("Zero payment test: PASSED");
        }

        try {
            processor.processPayment(-500);
            System.out.println("Negative payment test: FAILED");

        } catch (IllegalArgumentException e) {
            System.out.println("Negative payment test: PASSED");
        }
    }
}