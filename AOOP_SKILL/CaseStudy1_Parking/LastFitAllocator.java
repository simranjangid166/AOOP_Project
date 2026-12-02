import java.util.*;

public class LastFitAllocator extends AbstractSpotAllocator {

    public LastFitAllocator(List<ParkingSpace> spaces) {
        super(spaces);
    }

    @Override
    protected ParkingSpace chooseSpace(Vehicle v) {
        for (int i = spaces.size() - 1; i >= 0; i--) {
            ParkingSpace s = spaces.get(i);

            if (s.isAvailable() && s.canFit(v)) {
                return s;
            }
        }
        return null;
    }
}
