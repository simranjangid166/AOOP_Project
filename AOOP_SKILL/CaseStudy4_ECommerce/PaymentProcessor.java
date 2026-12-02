public interface PaymentProcessor {

    boolean processPayment(double amount);

    default void validateAmount(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException(
                "Payment amount must be greater than zero."
            );
        }
    }
}