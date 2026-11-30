public class ParkingSpace {
    private int spaceId;
    private String supportedVehicleType;
    private Vehicle vehicle;

    public ParkingSpace(int spaceId, String supportedVehicleType) {
        if (spaceId <= 0 || supportedVehicleType == null) {
            throw new IllegalArgumentException("Invalid space");
        }

        this.spaceId = spaceId;
        this.supportedVehicleType = supportedVehicleType.toUpperCase();
    }

    public boolean isAvailable() {
        return vehicle == null;
    }

    public boolean canFit(Vehicle v) {
        return supportedVehicleType.equals(v.getVehicleType());
    }

    public void occupy(Vehicle v) {
        if (!isAvailable() || !canFit(v)) {
            throw new IllegalStateException("Space cannot be occupied");
        }
        vehicle = v;
    }

    public boolean release(Vehicle v) {
        if (v == null || vehicle == null ||
            !vehicle.getRegistrationNumber().equals(v.getRegistrationNumber())) {
            return false;
        }

        vehicle = null;
        return true;
    }

    public int getSpaceId() {
        return spaceId;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }
}
