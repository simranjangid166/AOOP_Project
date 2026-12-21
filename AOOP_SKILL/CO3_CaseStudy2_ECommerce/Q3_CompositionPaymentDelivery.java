// your code goes here
interface Payment{
    void pay(double amount);
}

class Card implements Payment{
    public void pay(double amount){
        System.out.println("Paid by Card: Rs." + amount);
    }
}

class UPI implements Payment{
    public void pay(double amount){
        System.out.println("Paid by UPI: Rs." + amount);
    }
}

class Wallet implements Payment{
    public void pay(double amount){
        System.out.println("Paid by Wallet: Rs." + amount);
    }
}

interface Delivery{
    void deliver(String product);
}

class StandardDelivery implements Delivery{
    public void deliver(String product){
        System.out.println(product + " sent by Standard Delivery");
    }
}

class ExpressDelivery implements Delivery{
    public void deliver(String product){
        System.out.println(product + " sent by Express Delivery");
    }
}

class StorePickup implements Delivery{
    public void deliver(String product){
        System.out.println(product + " ready for Store Pickup");
    }
}

class DroneDelivery implements Delivery{
    public void deliver(String product){
        System.out.println(product + " sent by Drone");
    }
}

class ShoppingOrder{
    Payment payment;
    Delivery delivery;

    ShoppingOrder(Payment payment, Delivery delivery){
        this.payment = payment;
        this.delivery = delivery;
    }

    void process(String product, double amount){
        payment.pay(amount);
        delivery.deliver(product);
    }
}

public class Q3_CompositionPaymentDelivery{
    public static void main(String[] args){
        int paymentMethods = 3;
        int deliveryMethods = 4;

        System.out.println("Total combinations: " + (paymentMethods * deliveryMethods));

        ShoppingOrder order = new ShoppingOrder(new UPI(), new DroneDelivery());
        order.process("Laptop", 50000);

        System.out.println("Composition is preferred over inheritance.");
        System.out.println("It allows independent selection of payment and delivery.");
    }
}