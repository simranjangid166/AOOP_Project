// your code goes here
import java.util.function.*;
public class Q4_ElevatorCommandFunctional {
    interface Command { void execute(); }
    static class Request { int floor; Request(int f) { floor=f; } }
    interface Handler { boolean handle(Request r); }
    static class EmergencyHandler implements Handler {
        Handler next; EmergencyHandler(Handler n) { next=n; }
        public boolean handle(Request r) { System.out.println("Emergency check passed"); return next == null || next.handle(r); }
    }
    static class FloorHandler implements Handler {
        public boolean handle(Request r) { if (r.floor < 0 || r.floor > 10) { System.out.println("Invalid floor"); return false; } System.out.println("Request accepted: " + r.floor); return true; }
    }
    public static void main(String[] args) {
        Request r = new Request(4);
        Command command = () -> System.out.println("Moving lift to " + r.floor);
        new EmergencyHandler(new FloorHandler()).handle(r);
        command.execute();
        Predicate<Integer> valid = f -> f >= 0 && f <= 10;
        Function<Integer,String> label = f -> "Floor " + f;
        Consumer<String> display = System.out::println;
        Supplier<Integer> currentFloor = () -> 2;
        display.accept(label.apply(currentFloor.get()));
        System.out.println(valid.test(r.floor));
    }
}
