public class UpiProcessor implements PaymentProcessor {

    @Override
    public boolean processPayment(double amount) {
        validateAmount(amount);

        System.out.println("Processing UPI Payment...");
        System.out.println("Amount: Rs. " + amount);
        System.out.println("UPI Payment Successful!");

        return true;
    }
}