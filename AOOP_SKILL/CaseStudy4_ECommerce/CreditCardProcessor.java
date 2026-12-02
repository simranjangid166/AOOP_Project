public class CreditCardProcessor implements PaymentProcessor {

    @Override
    public boolean processPayment(double amount) {
        validateAmount(amount);

        System.out.println("Processing Credit Card Payment...");
        System.out.println("Amount: Rs. " + amount);
        System.out.println("Credit Card Payment Successful!");

        return true;
    }
}
