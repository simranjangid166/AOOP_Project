// your code goes here
public class Q4_TransactionState {
    enum State { CREATED, VALIDATED, PROCESSING, SUCCESS, FAILED, REFUNDED }
    static State move(State s, String event) {
        return switch (s) {
            case CREATED -> event.equals("validate") ? State.VALIDATED : State.FAILED;
            case VALIDATED -> event.equals("pay") ? State.PROCESSING : State.FAILED;
            case PROCESSING -> event.equals("success") ? State.SUCCESS : State.FAILED;
            case SUCCESS -> event.equals("refund") ? State.REFUNDED : State.SUCCESS;
            default -> s;
        };
    }
    public static void main(String[] args) {
        System.out.println("Five Boolean flags: 2^5 = " + (int)Math.pow(2,5) + " combinations");
        State s = State.CREATED;
        s = move(s, "validate"); System.out.println(s);
        s = move(s, "pay"); System.out.println(s);
        s = move(s, "success"); System.out.println(s);
        s = move(s, "refund"); System.out.println(s);
    }
}
