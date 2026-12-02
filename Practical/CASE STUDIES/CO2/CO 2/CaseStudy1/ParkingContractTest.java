
public class ParkingContractTest {

    public static void main(String[] args) {

        SpotAllocator allocator =
            new SaboteurSpotAllocator(2);

        System.out.println("Initial spaces: "
                + allocator.getAvailableSpaces());

        allocator.allocate("CAR101", "CAR");
        allocator.allocate("BIKE101", "BIKE");
        allocator.allocate("TRUCK101", "TRUCK");

        System.out.println("Spaces after 3 allocations: "
                + allocator.getAvailableSpaces());

        if (allocator.getAvailableSpaces() < 0) {
            System.out.println("TEST FAILED: Contract violated!");
        } else {
            System.out.println("TEST PASSED");
        }
    }
}
