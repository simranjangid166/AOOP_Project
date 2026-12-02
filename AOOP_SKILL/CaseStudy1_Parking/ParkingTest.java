import java.util.*;

public class ParkingTest {

    public static void check(boolean condition, String message) {
        if (condition) {
            System.out.println("PASS: " + message);
        } else {
            System.out.println("FAIL: " + message);
        }
    }

    public static List<ParkingSpace> createSpaces() {
        return Arrays.asList(
            new ParkingSpace(1, "CAR"),
            new ParkingSpace(2, "CAR")
        );
    }

    public static void runTests(String name, SpotAllocator allocator) {
        System.out.println("\nTesting: " + name);

        try {
            check(allocator.getAvailableSpaces() == 2,
                  "Initial availability");

            Vehicle car = new Vehicle("TS01", "CAR");
            ParkingSpace allocated = allocator.allocate(car);

            if (allocated == null) {
                check(false, "Vehicle allocated");
                return;
            }

            check(true, "Vehicle allocated");
            check(!allocated.isAvailable(), "Space becomes occupied");

            check(allocator.getAvailableSpaces() == 1,
                  "Availability decreases");

            boolean duplicateRejected = false;

            try {
                allocator.allocate(car);
            } catch (IllegalStateException e) {
                duplicateRejected = true;
            }

            check(duplicateRejected, "Duplicate allocation rejected");

            Vehicle bike = new Vehicle("TS02", "BIKE");
            boolean incompatibleRejected = false;

            try {
                allocator.allocate(bike);
            } catch (IllegalStateException e) {
                incompatibleRejected = true;
            }

            check(incompatibleRejected, "Incompatible vehicle rejected");

            check(allocator.release(car), "Vehicle successfully released");

            check(allocator.getAvailableSpaces() == 2,
                  "Availability restored");

            boolean nullRejected = false;

            try {
                allocator.allocate(null);
            } catch (IllegalArgumentException e) {
                nullRejected = true;
            }

            check(nullRejected, "Null vehicle rejected");

        } catch (Exception e) {
            System.out.println("UNEXPECTED FAILURE: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        runTests("First Fit Allocator",
            new FirstFitAllocator(createSpaces()));

        runTests("Last Fit Allocator",
            new LastFitAllocator(createSpaces()));

        runTests("Round Robin Allocator",
            new RoundRobinAllocator(createSpaces()));

        runTests("Saboteur Allocator",
            new SaboteurAllocator());
    }
}
