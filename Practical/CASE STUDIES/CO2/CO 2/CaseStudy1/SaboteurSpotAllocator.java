
import java.util.HashSet;
import java.util.Set;

public class SaboteurSpotAllocator implements SpotAllocator {

    private final int totalSpaces;
    private final Set<String> allocatedVehicles = new HashSet<>();

    public SaboteurSpotAllocator(int totalSpaces) {
        this.totalSpaces = totalSpaces;
    }

    @Override
    public boolean allocate(String vehicleNumber, String vehicleType) {

        // Intentional contract violation:
        // Accepts invalid vehicle numbers and types.
        allocatedVehicles.add(vehicleNumber);

        // Incorrectly returns true even when parking is full.
        return true;
    }

    @Override
    public int getAvailableSpaces() {

        // Incorrectly allows negative availability.
        return totalSpaces - allocatedVehicles.size();
    }
}

