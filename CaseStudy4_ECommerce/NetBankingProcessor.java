public class NetBankingProcessor implements PaymentProcessor {

    @Override
    public boolean processPayment(double amount) {
        validateAmount(amount);

        System.out.println("Processing Net Banking Payment...");
        System.out.println("Amount: Rs. " + amount);
        System.out.println("Net Banking Payment Successful!");

        return true;
    }
}