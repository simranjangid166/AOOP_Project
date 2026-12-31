import java.util.Random;

public class ChaosTest {
    public enum Fault {
        NONE,
        HTTP_503,
        SLOW_RESPONSE,
        TCP_RESET
    }

    private final Random random;

    public ChaosTest(long seed) {
        random = new Random(seed);
    }

    // Deterministic fault selection: 10% each fault, 70% no injected fault.
    public Fault chooseFault() {
        int value = random.nextInt(100);

        if (value < 10) {
            return Fault.HTTP_503;
        }
        if (value < 20) {
            return Fault.SLOW_RESPONSE;
        }
        if (value < 30) {
            return Fault.TCP_RESET;
        }
        return Fault.NONE;
    }

    public static boolean latencyIncreaseBelowFivePercent(double baselineMs, double newMs) {
        if (baselineMs <= 0) {
            throw new IllegalArgumentException("Baseline latency must be positive");
        }

        double increase = ((newMs - baselineMs) / baselineMs) * 100.0;
        return increase < 5.0;
    }
}
