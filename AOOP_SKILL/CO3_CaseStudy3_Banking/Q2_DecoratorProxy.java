// your code goes here
public class Q2_DecoratorProxy {
    interface Transaction { void execute(double amount); }
    static class BasicTransaction implements Transaction {
        public void execute(double amount) { System.out.println("Payment processed: " + amount); }
    }
    static class Decorator implements Transaction {
        Transaction next;
        Decorator(Transaction next) { this.next = next; }
        public void execute(double amount) { next.execute(amount); }
    }
    static class Logging extends Decorator {
        Logging(Transaction t) { super(t); }
        public void execute(double amount) { System.out.println("LOG: starting"); next.execute(amount); }
    }
    static class Security extends Decorator {
        Security(Transaction t) { super(t); }
        public void execute(double amount) {
            if (amount <= 0) { System.out.println("Rejected"); return; }
            System.out.println("Security checked"); next.execute(amount);
        }
    }
    static class TransactionProxy implements Transaction {
        Transaction real = new BasicTransaction();
        public void execute(double amount) {
            System.out.println("Proxy: access check");
            if (amount <= 100000) real.execute(amount);
            else System.out.println("Limit exceeded");
        }
    }
    public static void main(String[] args) {
        Transaction t = new Logging(new Security(new BasicTransaction()));
        t.execute(1200);
        new TransactionProxy().execute(2500);
    }
}
