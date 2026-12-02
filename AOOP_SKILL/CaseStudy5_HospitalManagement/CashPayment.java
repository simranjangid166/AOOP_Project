public class CashPayment implements BillingStrategy {
    public double calculateBill(double amount) {
        return amount;
    }
}