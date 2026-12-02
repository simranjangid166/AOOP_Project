public class BillingService {
    public void generateBill(BillingStrategy strategy, double amount) {
        double finalAmount = strategy.calculateBill(amount);
        System.out.println("Original Bill: Rs. " + amount);
        System.out.println("Final Bill: Rs. " + finalAmount);
    }
}