// your code goes here
public class Q1_Adapter {
    interface PaymentGateway { boolean pay(double amount); }
    static class OldGateway { boolean makePayment(String value) { System.out.println("Old gateway paid: " + value); return true; } }
    static class NewGateway { boolean sendMoney(double amount) { System.out.println("New gateway paid: " + amount); return true; } }
    static class OldAdapter implements PaymentGateway {
        OldGateway gateway = new OldGateway();
        public boolean pay(double amount) { return gateway.makePayment("INR " + amount); }
    }
    static class NewAdapter implements PaymentGateway {
        NewGateway gateway = new NewGateway();
        public boolean pay(double amount) { return gateway.sendMoney(amount); }
    }
    public static void main(String[] args) {
        PaymentGateway a = new OldAdapter(), b = new NewAdapter();
        a.pay(500); b.pay(750);
    }
}
