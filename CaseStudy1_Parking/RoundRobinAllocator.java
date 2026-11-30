import java.util.*;

public class RoundRobinAllocator extends AbstractSpotAllocator {

    private int nextIndex = 0;

    public RoundRobinAllocator(List<ParkingSpace> spaces) {
        super(spaces);
    }

    @Override
    protected ParkingSpace chooseSpace(Vehicle v) {
        int size = spaces.size();

        for (int i = 0; i < size; i++) {
            int index = (nextIndex + i) % size;
            ParkingSpace s = spaces.get(index);

            if (s.isAvailable() && s.canFit(v)) {
                nextIndex = (index + 1) % size;
                return s;
            }
        }
        return null;
    }
}
