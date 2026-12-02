public class BankingTest {

    public static void testDeposit(BankAccount account) {
        account.deposit(500);
        System.out.println(account.getAccountType()
                + " balance: Rs. " + account.getBalance());
    }

    public static void testWithdrawal(Withdrawable account) {
        account.withdraw(1000);
        System.out.println("Balance after withdrawal: Rs. "
                + ((BankAccount) account).getBalance());
    }

    public static void main(String[] args) {
        SavingsAccount savings = new SavingsAccount("SA101", 10000);
        CurrentAccount current = new CurrentAccount("CA101", 15000, 5000);
        FixedDepositAccount fixed = new FixedDepositAccount("FD101", 20000, 7);

        System.out.println("ONLINE BANKING SYSTEM");
        System.out.println("---------------------");

        testDeposit(savings);
        testDeposit(current);
        testDeposit(fixed);

        System.out.println("\\nWithdrawal Testing:");

        testWithdrawal(savings);
        testWithdrawal(current);

        System.out.println("\\nFixed Deposit Testing:");

        try {
            fixed.closeAtMaturity();
        } catch (IllegalStateException e) {
            System.out.println("Before maturity: " + e.getMessage());
        }

        fixed.markAsMatured();
        double amount = fixed.closeAtMaturity();

        System.out.println("Maturity amount: Rs. " + amount);

        System.out.println("\\nLSP Test completed successfully.");
    }
}