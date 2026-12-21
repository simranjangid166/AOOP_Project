// your code goes here
public class Q2_ElevatorStrategy {
    interface MovementStrategy { int nextFloor(int current); }
    static class Up implements MovementStrategy { public int nextFloor(int f) { return f + 1; } }
    static class Down implements MovementStrategy { public int nextFloor(int f) { return f - 1; } }
    static class Elevator {
        MovementStrategy strategy;
        Elevator(MovementStrategy s) { strategy = s; }
        void setStrategy(MovementStrategy s) { strategy = s; }
        void move(int floor) { System.out.println("Next floor: " + strategy.nextFloor(floor)); }
    }
    public static void main(String[] args) {
        Elevator e = new Elevator(new Up()); e.move(2);
        e.setStrategy(new Down()); e.move(2);
        System.out.println("Strategy: behaviour selected at runtime. Template Method: fixed algorithm skeleton. Sealed switch: closed set of states.");
    }
}
