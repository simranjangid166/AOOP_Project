public class SaboteurAllocator implements SpotAllocator {

    @Override
    public ParkingSpace allocate(Vehicle v) {
        return null;
    }

    @Override
    public boolean release(Vehicle v) {
        return false;
    }

    @Override
    public int getAvailableSpaces() {
        return 2;
    }
}
