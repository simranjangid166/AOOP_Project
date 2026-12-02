public class SavingsAccount extends BankAccount implements Withdrawable {
    public SavingsAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0 || amount > balance)
            throw new IllegalArgumentException("Invalid withdrawal");

        balance -= amount;
    }

    @Override
    public String getAccountType() {
        return "Savings Account";
    }
}