
import java.util.HashSet;
import java.util.Set;

public class PrioritySpotAllocator implements SpotAllocator {

    private final int totalSpaces;
    private final Set<String> allocatedVehicles;

    public PrioritySpotAllocator(int totalSpaces) {

        if (totalSpaces <= 0) {
            throw new IllegalArgumentException(
                "Total spaces must be greater than zero"
            );
        }

        this.totalSpaces = totalSpaces;
        this.allocatedVehicles = new HashSet<>();
    }

    @Override
    public boolean allocate(String vehicleNumber, String vehicleType) {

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

        if (allocatedVehicles.contains(vehicleNumber)) {
            return false;
        }

        int available = getAvailableSpaces();

        // Reserve one space for priority vehicles (TRUCK)
        if (!vehicleType.equals("TRUCK") && available <= 1) {
            return false;
        }

        if (available <= 0) {
            return false;
        }

        allocatedVehicles.add(vehicleNumber);

        return true;
    }

    @Override
    public int getAvailableSpaces() {
        return totalSpaces - allocatedVehicles.size();
    }
}
