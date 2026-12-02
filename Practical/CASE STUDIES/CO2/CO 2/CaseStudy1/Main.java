
public class Main {

    public static void main(String[] args) {

        SpotAllocator allocator =
            new StandardSpotAllocator(5);

        System.out.println("Smart Parking Management System");

        System.out.println("Car allocation: "
                + allocator.allocate("CAR101", "CAR"));

        System.out.println("Bike allocation: "
                + allocator.allocate("BIKE101", "BIKE"));

        System.out.println("Available spaces: "
                + allocator.getAvailableSpaces());
    }
}
