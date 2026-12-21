// your code goes here
interface Payment{
    void pay(double amount);
}

interface Refundable{
    void refund(double amount);
}

class CardPayment implements Payment, Refundable{
    public void pay(double amount){
        System.out.println("Card payment: Rs." + amount);
    }
    public void refund(double amount){
        System.out.println("Refund processed: Rs." + amount);
    }
}

class UPIPayment implements Payment{
    public void pay(double amount){
        System.out.println("UPI payment: Rs." + amount);
    }
}

interface Discount{
    double apply(double amount);
}

class NoDiscount implements Discount{
    public double apply(double amount){
        return amount;
    }
}

class FestivalDiscount implements Discount{
    public double apply(double amount){
        return amount * 0.90;
    }
}

class Checkout{
    Payment payment;
    Discount discount;

    Checkout(Payment payment, Discount discount){
        this.payment = payment;
        this.discount = discount;
    }

    void complete(double amount){
        double finalAmount = discount.apply(amount);
        payment.pay(finalAmount);
    }
}

public class Q2_LSP_ISP_PaymentDiscount{
    public static void main(String[] args){
        Checkout c1 = new Checkout(new CardPayment(), new FestivalDiscount());
        c1.complete(1000);

        Checkout c2 = new Checkout(new UPIPayment(), new NoDiscount());
        c2.complete(500);

        System.out.println("LSP: Subclasses can replace parent types safely.");
        System.out.println("ISP: Classes implement only required interfaces.");
    }
}