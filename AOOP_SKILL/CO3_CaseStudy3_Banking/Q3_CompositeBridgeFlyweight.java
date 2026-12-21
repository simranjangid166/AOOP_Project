// your code goes here
import java.util.*;
public class Q3_CompositeBridgeFlyweight {
    interface Account { double balance(); }
    static class Savings implements Account {
        double amount; Savings(double amount) { this.amount = amount; }
        public double balance() { return amount; }
    }
    static class AccountGroup implements Account {
        List<Account> accounts = new ArrayList<>();
        void add(Account a) { accounts.add(a); }
        public double balance() { return accounts.stream().mapToDouble(Account::balance).sum(); }
    }
    interface ReportFormat { void print(String text); }
    static class Pdf implements ReportFormat { public void print(String s) { System.out.println("PDF: " + s); } }
    static class Text implements ReportFormat { public void print(String s) { System.out.println("TEXT: " + s); } }
    static class AccountReport {
        ReportFormat format; AccountReport(ReportFormat f) { format = f; }
        void show(Account a) { format.print("Balance = " + a.balance()); }
    }
    static class Currency {
        private static final Map<String,Currency> cache = new HashMap<>();
        String code; private Currency(String c) { code = c; }
        static Currency get(String c) { return cache.computeIfAbsent(c, Currency::new); }
    }
    public static void main(String[] args) {
        AccountGroup group = new AccountGroup();
        group.add(new Savings(1000)); group.add(new Savings(2500));
        new AccountReport(new Pdf()).show(group);
        System.out.println(Currency.get("INR") == Currency.get("INR"));
    }
}
