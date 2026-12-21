// your code goes here
import java.util.*;

class Product {
    String name;
    double price;

    Product(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

class Order {
    List<Product> products = new ArrayList<>();

    void addProduct(Product p) {
        products.add(p);
    }

    double calculateTotal() {
        double total = 0;
        for(Product p : products) {
            total += p.price;
        }
        return total;
    }
}

class OrderRepository {
    void saveOrder(Order order) {
        System.out.println("Order saved successfully.");
    }
}

class InvoiceService {
    void generateInvoice(Order order) {
        System.out.println("Invoice generated.");
        System.out.println("Total Amount: Rs." + order.calculateTotal());
    }
}

class DeliveryService {
    void scheduleDelivery(Order order) {
        System.out.println("Delivery scheduled successfully.");
    }
}

class OrderManager {
    OrderRepository repository = new OrderRepository();
    InvoiceService invoice = new InvoiceService();
    DeliveryService delivery = new DeliveryService();

    void placeOrder(Order order) {
        repository.saveOrder(order);
        invoice.generateInvoice(order);
        delivery.scheduleDelivery(order);
    }
}

public class Q1_OrderManagerSRP_OCP {
    public static void main(String[] args) {
        Order order = new Order();

        order.addProduct(new Product("Laptop", 50000));
        order.addProduct(new Product("Mouse", 500));

        OrderManager manager = new OrderManager();
        manager.placeOrder(order);

        System.out.println("Order Total: Rs." + order.calculateTotal());

        System.out.println("\nSRP: Each class has one responsibility.");
        System.out.println("OCP: Software should be open for extension but closed for modification.");
    }
}