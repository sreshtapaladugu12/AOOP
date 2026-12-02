
import java.util.HashSet;
import java.util.Set;

public class StandardSpotAllocator implements SpotAllocator {

    private final int totalSpaces;
    private final Set<String> allocatedVehicles;

    // Constructor
    public StandardSpotAllocator(int totalSpaces) {

        if (totalSpaces <= 0) {
            throw new IllegalArgumentException(
                "Total spaces must be greater than zero"
            );
        }

        this.totalSpaces = totalSpaces;
        this.allocatedVehicles = new HashSet<>();
    }

    // Allocate parking space
    @Override
    public boolean allocate(String vehicleNumber, String vehicleType) {

        // Check preconditions
        if (vehicleNumber == null || vehicleNumber.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Vehicle number cannot be empty"
            );
        }

        if (vehicleType == null ||
            !(vehicleType.equals("CAR") ||
              vehicleType.equals("BIKE") ||
              vehicleType.equals("TRUCK"))) {

            throw new IllegalArgumentException(
                "Invalid vehicle type"
            );
        }

        // Check duplicate vehicle
        if (allocatedVehicles.contains(vehicleNumber)) {
            return false;
        }

        // Check parking availability
        if (getAvailableSpaces() <= 0) {
            return false;
        }

        allocatedVehicles.add(vehicleNumber);

        return true;
    }

    // Get available parking spaces
    @Override
    public int getAvailableSpaces() {
        return totalSpaces - allocatedVehicles.size();
    }
}
