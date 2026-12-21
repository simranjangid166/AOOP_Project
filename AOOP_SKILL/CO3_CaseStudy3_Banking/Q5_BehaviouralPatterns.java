// your code goes here
import java.util.*;
public class Q5_BehaviouralPatterns {
    interface PaymentStrategy { void pay(double amount); }
    static class Card implements PaymentStrategy { public void pay(double a) { System.out.println("Card payment " + a); } }
    static class Upi implements PaymentStrategy { public void pay(double a) { System.out.println("UPI payment " + a); } }
    interface Observer { void update(String message); }
    static class Customer implements Observer { String name; Customer(String n) { name=n; } public void update(String m) { System.out.println(name + ": " + m); } }
    static class TransactionEvent {
        List<Observer> listeners = new ArrayList<>();
        void subscribe(Observer o) { listeners.add(o); }
        void publish(String m) { for (Observer o : listeners) o.update(m); }
    }
    interface Command { void run(); }
    public static void main(String[] args) {
        PaymentStrategy strategy = new Upi(); strategy.pay(900);
        TransactionEvent event = new TransactionEvent();
        event.subscribe(new Customer("Asha")); event.publish("Payment completed");
        Command audit = () -> System.out.println("Audit record saved");
        audit.run();
    }
}
