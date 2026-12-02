public class FixedDepositAccount extends BankAccount {
    private double interestRate;
    private boolean matured;

    public FixedDepositAccount(String accountNumber, double balance, double interestRate) {
        super(accountNumber, balance);

        if (interestRate < 0)
            throw new IllegalArgumentException("Invalid interest rate");

        this.interestRate = interestRate;
        this.matured = false;
    }

    public void markAsMatured() {
        matured = true;
    }

    public double closeAtMaturity() {
        if (!matured)
            throw new IllegalStateException("Fixed deposit has not matured");

        double amount = balance + (balance * interestRate / 100);
        balance = 0;
        return amount;
    }

    @Override
    public String getAccountType() {
        return "Fixed Deposit Account";
    }
}