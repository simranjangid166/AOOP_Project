// your code goes here
public class Q1_ElevatorState {
    enum State { IDLE, MOVING_UP, MOVING_DOWN, DOOR_OPEN, EMERGENCY, MAINTENANCE }
    static class Elevator {
        State state = State.IDLE;
        void event(String e) {
            switch (e) {
                case "up" -> { if (state == State.IDLE || state == State.DOOR_OPEN) state = State.MOVING_UP; }
                case "down" -> { if (state == State.IDLE || state == State.DOOR_OPEN) state = State.MOVING_DOWN; }
                case "stop" -> state = State.IDLE;
                case "door" -> { if (state == State.IDLE) state = State.DOOR_OPEN; }
                case "emergency" -> state = State.EMERGENCY;
                case "service" -> { if (state == State.IDLE) state = State.MAINTENANCE; }
                case "reset" -> { if (state == State.EMERGENCY) state = State.IDLE; }
            }
            System.out.println(state);
        }
    }
    public static void main(String[] args) {
        System.out.println("Four Boolean flags: 2^4 = 16 combinations; many are invalid.");
        Elevator e = new Elevator();
        e.event("up"); e.event("stop"); e.event("door"); e.event("emergency"); e.event("reset");
    }
}
