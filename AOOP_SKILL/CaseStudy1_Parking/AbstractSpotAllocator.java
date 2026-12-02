import java.util.*;

public abstract class AbstractSpotAllocator implements SpotAllocator {

    protected List<ParkingSpace> spaces;

    public AbstractSpotAllocator(List<ParkingSpace> spaces) {
        if (spaces == null) {
            throw new IllegalArgumentException("Spaces cannot be null");
        }

        this.spaces = new ArrayList<>(spaces);
    }

    protected abstract ParkingSpace chooseSpace(Vehicle v);

    @Override
    public ParkingSpace allocate(Vehicle v) {
        if (v == null) {
            throw new IllegalArgumentException("Vehicle cannot be null");
        }

        for (ParkingSpace s : spaces) {
            if (!s.isAvailable() &&
                s.getVehicle().getRegistrationNumber()
                    .equals(v.getRegistrationNumber())) {
                throw new IllegalStateException("Vehicle already parked");
            }
        }

        ParkingSpace selected = chooseSpace(v);

        if (selected == null) {
            throw new IllegalStateException("No suitable parking space available");
        }

        selected.occupy(v);
        return selected;
    }

    @Override
    public boolean release(Vehicle v) {
        if (v == null) {
            throw new IllegalArgumentException("Vehicle cannot be null");
        }

        for (ParkingSpace s : spaces) {
            if (s.release(v)) {
                return true;
            }
        }

        return false;
    }

    @Override
    public int getAvailableSpaces() {
        int count = 0;

        for (ParkingSpace s : spaces) {
            if (s.isAvailable()) {
                count++;
            }
        }

        return count;
    }
}
