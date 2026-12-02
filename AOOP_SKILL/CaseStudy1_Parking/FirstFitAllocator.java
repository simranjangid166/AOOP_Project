import java.util.*;

public class FirstFitAllocator extends AbstractSpotAllocator {

    public FirstFitAllocator(List<ParkingSpace> spaces) {
        super(spaces);
    }

    @Override
    protected ParkingSpace chooseSpace(Vehicle v) {
        for (ParkingSpace s : spaces) {
            if (s.isAvailable() && s.canFit(v)) {
                return s;
            }
        }
        return null;
    }
}
