public interface SpotAllocator {
    ParkingSpace allocate(Vehicle vehicle);
    boolean release(Vehicle vehicle);
    int getAvailableSpaces();
}
