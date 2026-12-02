public class InsurancePayment implements BillingStrategy {
    public double calculateBill(double amount) {
        return amount * 0.80;
    }
}