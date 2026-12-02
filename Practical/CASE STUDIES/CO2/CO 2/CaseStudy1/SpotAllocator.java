
/**
 * Smart Parking Management System
 * Case Study 1 - Design by Contract
 *
 * Preconditions:
 * 1. Vehicle number must not be null or empty.
 * 2. Vehicle type must be valid.
 *
 * Postconditions:
 * 1. If allocation succeeds, a parking space is assigned.
 * 2. A vehicle cannot be allocated twice.
 * 3. If allocation fails, parking availability remains unchanged.
 *
 * Class Invariants:
 * 1. Available parking spaces cannot be negative.
 * 2. Allocated spaces cannot exceed total capacity.
 * 3. Each vehicle must have a unique allocation.
 */
public interface SpotAllocator {

    /**
     * Allocates a parking space to a vehicle.
     *
     * @param vehicleNumber unique vehicle registration number
     * @param vehicleType type of vehicle (CAR, BIKE, TRUCK)
     * @return true if parking is allocated, otherwise false
     */
    boolean allocate(String vehicleNumber, String vehicleType);

    /**
     * Returns the number of available parking spaces.
     *
     * @return available parking spaces
     */
    int getAvailableSpaces();
}
