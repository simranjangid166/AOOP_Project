public class CurrentAccount extends BankAccount implements Withdrawable {
    private double overdraftLimit;

    public CurrentAccount(String accountNumber, double balance, double overdraftLimit) {
        super(accountNumber, balance);

        if (overdraftLimit < 0)
            throw new IllegalArgumentException("Invalid overdraft limit");

        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0 || amount > balance + overdraftLimit)
            throw new IllegalArgumentException("Withdrawal limit exceeded");

        balance -= amount;
    }

    @Override
    public String getAccountType() {
        return "Current Account";
    }
}