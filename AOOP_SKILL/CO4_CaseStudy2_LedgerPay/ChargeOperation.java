import java.io.IOException;

@FunctionalInterface
public interface ChargeOperation {
    void charge(String idempotencyKey, long amount) throws IOException;
}
