// your code goes here
import java.util.*;
public class Q3_ElevatorObserver {
    interface Listener { void onEvent(String event); }
    static class Display implements Listener { public void onEvent(String e) { System.out.println("Display: " + e); } }
    static class Alarm implements Listener { public void onEvent(String e) { System.out.println("Alarm: " + e); } }
    static class EventBus {
        List<Listener> listeners = new ArrayList<>();
        void subscribe(Listener l) { listeners.add(l); }
        void unsubscribe(Listener l) { listeners.remove(l); }
        void publish(String event) { for (Listener l : List.copyOf(listeners)) l.onEvent(event); }
    }
    public static void main(String[] args) {
        EventBus bus = new EventBus();
        bus.subscribe(new Display()); bus.subscribe(new Alarm());
        bus.publish("Lift reached floor 5");
        bus.publish("Emergency stop");
    }
}
