// your code goes here
interface Product{
    void display();
}

class Book implements Product{
    public void display(){
        System.out.println("Book Product");
    }
}

class Mobile implements Product{
    public void display(){
        System.out.println("Mobile Product");
    }
}

// Factory Method
abstract class ProductFactory{
    abstract Product createProduct();
}

class BookFactory extends ProductFactory{
    Product createProduct(){
        return new Book();
    }
}

class MobileFactory extends ProductFactory{
    Product createProduct(){
        return new Mobile();
    }
}

// Abstract Factory
interface StoreFactory{
    Product createProduct();
    String createPackaging();
}

class BookStore implements StoreFactory{
    public Product createProduct(){
        return new Book();
    }

    public String createPackaging(){
        return "Paper Packaging";
    }
}

class MobileStore implements StoreFactory{
    public Product createProduct(){
        return new Mobile();
    }

    public String createPackaging(){
        return "Protective Packaging";
    }
}

// Builder Pattern
class Order{
    String customer;
    String address;
    String coupon;
    boolean giftWrap;

    Order(String customer, String address, String coupon, boolean giftWrap){
        this.customer = customer;
        this.address = address;
        this.coupon = coupon;
        this.giftWrap = giftWrap;
    }

    void display(){
        System.out.println("Customer: " + customer);
        System.out.println("Address: " + address);
        System.out.println("Coupon: " + coupon);
        System.out.println("Gift Wrap: " + giftWrap);
    }

    static class Builder{
        String customer;
        String address;
        String coupon = "None";
        boolean giftWrap;

        Builder(String customer, String address){
            this.customer = customer;
            this.address = address;
        }

        Builder coupon(String coupon){
            this.coupon = coupon;
            return this;
        }

        Builder giftWrap(boolean value){
            this.giftWrap = value;
            return this;
        }

        Order build(){
            return new Order(customer, address, coupon, giftWrap);
        }
    }
}

public class Q4_CreationalPatterns{
    public static void main(String[] args){
        ProductFactory f1 = new BookFactory();
        f1.createProduct().display();

        ProductFactory f2 = new MobileFactory();
        f2.createProduct().display();

        StoreFactory store = new BookStore();
        store.createProduct().display();
        System.out.println(store.createPackaging());

        Order order = new Order.Builder("Simu", "Delhi")
            .coupon("SAVE10")
            .giftWrap(true)
            .build();

        order.display();

        System.out.println("Factory Method creates individual objects.");
        System.out.println("Abstract Factory creates related product families.");
        System.out.println("Builder constructs complex objects step by step.");
    }
}