
public sealed interface PaymentFailure
        permits InsufficientBalance, UpiUnavailable {
}

record InsufficientBalance(String message)
        implements PaymentFailure {
}

record UpiUnavailable(String message)
        implements PaymentFailure {
}
