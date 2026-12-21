// your code goes here
import java.util.*;

class AppConfig{
    private static final AppConfig instance = new AppConfig();

    private AppConfig(){
    }

    static AppConfig getInstance(){
        return instance;
    }

    void display(){
        System.out.println("Singleton Configuration");
    }
}

// Prototype
class ProductPrototype{
    String name;

    ProductPrototype(String name){
        this.name = name;
    }

    ProductPrototype copy(){
        return new ProductPrototype(name);
    }
}

// Object Pool
class Connection{
    int id;

    Connection(int id){
        this.id = id;
    }

    void use(){
        System.out.println("Using Connection: " + id);
    }
}

class ConnectionPool{
    Queue<Connection> pool = new LinkedList<>();

    ConnectionPool(int size){
        for(int i = 1; i <= size; i++){
            pool.add(new Connection(i));
        }
    }

    Connection acquire(){
        return pool.poll();
    }

    void release(Connection c){
        if(c != null){
            pool.offer(c);
        }
    }
}

// Dependency Injection
class ProductService{
    String environment;

    ProductService(String environment){
        this.environment = environment;
    }

    void display(){
        System.out.println("Environment: " + environment);
    }
}

public class Q5_ObjectLifetimes{
    public static void main(String[] args){
        AppConfig config = AppConfig.getInstance();
        config.display();

        ProductPrototype original = new ProductPrototype("Laptop");
        ProductPrototype copy = original.copy();

        System.out.println("Prototype Copy: " + copy.name);

        ConnectionPool pool = new ConnectionPool(2);
        Connection c = pool.acquire();

        c.use();
        pool.release(c);

        ProductService service = new ProductService("Testing");
        service.display();

        System.out.println("Singleton: One shared instance.");
        System.out.println("Prototype: Copies existing objects.");
        System.out.println("Object Pool: Reuses existing objects.");
        System.out.println("Dependency Injection: Supplies dependencies externally.");

        System.out.println("\nSingleton disadvantages:");
        System.out.println("1. Global State");
        System.out.println("2. Hidden Dependencies");
        System.out.println("3. Testing Difficulties");
        System.out.println("4. Lifecycle Management");
    }
}