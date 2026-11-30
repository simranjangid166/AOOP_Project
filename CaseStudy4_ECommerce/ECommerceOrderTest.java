public class ECommerceOrderTest {

    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println(" E-COMMERCE ORDER PAYMENT SYSTEM");
        System.out.println("================================");

        double orderAmount = 2499.00;

        PaymentProcessor[] paymentMethods = {
            new CreditCardProcessor(),
            new UpiProcessor(),
            new NetBankingProcessor()
        };

        for (PaymentProcessor processor : paymentMethods) {
            System.out.println("\n----------------------------");
            PaymentContractTest.runContractTest(processor);
        }

        System.out.println("\n============================");
        System.out.println(" PROCESSING CUSTOMER ORDER");
        System.out.println("============================");

        PaymentProcessor selectedPayment = new UpiProcessor();

        try {
            boolean success =
                    selectedPayment.processPayment(orderAmount);

            if (success) {
                System.out.println("Order payment completed!");
                System.out.println("Order Status: CONFIRMED");
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Payment Failed: " + e.getMessage());
        }

        System.out.println("\nProgram Completed.");
    }
}