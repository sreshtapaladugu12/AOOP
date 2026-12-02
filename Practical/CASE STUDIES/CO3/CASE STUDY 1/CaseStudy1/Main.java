
import java.util.ArrayList;
import java.util.List;

// Domain-level ports
interface GPSPort {
    Waypoint getCurrentLocation();
}

interface RouteRepositoryPort {
    void saveRoute(List<Waypoint> route);
}

interface NotificationPort {
    void sendNotification(String message);
}

// Domain model
class Waypoint {
    private double x;
    private double y;

    Waypoint(double x, double y) {
        this.x = x;
        this.y = y;
    }

    // Law of Demeter: the caller asks the waypoint
    // for its distance instead of accessing its fields.
    public double distanceTo(Waypoint other) {
        double dx = x - other.x;
        double dy = y - other.y;
        return Math.sqrt(dx * dx + dy * dy);
    }
}

// Domain service depends only on interfaces.
class NavigationService {
    private GPSPort gps;
    private RouteRepositoryPort repository;
    private NotificationPort notification;

    NavigationService(
            GPSPort gps,
            RouteRepositoryPort repository,
            NotificationPort notification) {

        this.gps = gps;
        this.repository = repository;
        this.notification = notification;
    }

    public void planRoute(Waypoint destination) {

        Waypoint start = gps.getCurrentLocation();

        List<Waypoint> route = new ArrayList<>();
        route.add(start);
        route.add(destination);

        double distance = start.distanceTo(destination);

        repository.saveRoute(route);

        notification.sendNotification(
                "Route planned successfully.");

        System.out.println("Route distance: " + distance);
    }
}

// Infrastructure adapters
class GPSProviderAdapter implements GPSPort {
    public Waypoint getCurrentLocation() {
        System.out.println("Getting GPS location...");
        return new Waypoint(0, 0);
    }
}

class DatabaseAdapter implements RouteRepositoryPort {
    public void saveRoute(List<Waypoint> route) {
        System.out.println("Route saved to database.");
    }
}

class MessageAdapter implements NotificationPort {
    public void sendNotification(String message) {
        System.out.println("Notification: " + message);
    }
}

// Fake adapters for testing without real infrastructure
class FakeGPS implements GPSPort {
    public Waypoint getCurrentLocation() {
        return new Waypoint(0, 0);
    }
}

class FakeRepository implements RouteRepositoryPort {
    public void saveRoute(List<Waypoint> route) {
        System.out.println("Fake repository: route saved.");
    }
}

class FakeNotification implements NotificationPort {
    public void sendNotification(String message) {
        System.out.println("Fake notification: " + message);
    }
}

// Composition Root: creates and connects dependencies
class CompositionRoot {
    public static NavigationService createService() {

        GPSPort gps = new GPSProviderAdapter();
        RouteRepositoryPort repository = new DatabaseAdapter();
        NotificationPort notification = new MessageAdapter();

        return new NavigationService(
                gps, repository, notification);
    }
}

public class Main {
    public static void main(String[] args) {

        System.out.println("SMART NAVIGATION SYSTEM");
        System.out.println("-----------------------");

        // Normal application using infrastructure adapters
        NavigationService service =
                CompositionRoot.createService();

        service.planRoute(new Waypoint(3, 4));

        System.out.println();

        // Delete-the-infrastructure test:
        // Uses fake adapters instead of real GPS/database.
        System.out.println("TEST WITHOUT REAL INFRASTRUCTURE");

        NavigationService testService =
                new NavigationService(
                        new FakeGPS(),
                        new FakeRepository(),
                        new FakeNotification());

        testService.planRoute(new Waypoint(6, 8));

        System.out.println("Test completed successfully.");
    }
}
