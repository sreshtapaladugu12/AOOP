
import java.util.*;
import java.util.function.*;
import java.util.stream.*;

// QUESTION 1: STATE MACHINE

enum ElevatorState {
    IDLE, MOVING, DOOR_OPEN, EMERGENCY, MAINTENANCE
}

class Elevator {
    private ElevatorState state = ElevatorState.IDLE;

    public void changeState(ElevatorState next) {

        boolean valid = false;

        switch (state) {
            case IDLE:
                valid = next == ElevatorState.MOVING
                        || next == ElevatorState.MAINTENANCE
                        || next == ElevatorState.EMERGENCY;
                break;

            case MOVING:
                valid = next == ElevatorState.IDLE
                        || next == ElevatorState.DOOR_OPEN
                        || next == ElevatorState.EMERGENCY;
                break;

            case DOOR_OPEN:
                valid = next == ElevatorState.IDLE
                        || next == ElevatorState.MAINTENANCE
                        || next == ElevatorState.EMERGENCY;
                break;

            case EMERGENCY:
                valid = next == ElevatorState.IDLE;
                break;

            case MAINTENANCE:
                valid = next == ElevatorState.IDLE;
                break;
        }

        if (valid) {
            System.out.println(state + " -> " + next);
            state = next;
        } else {
            System.out.println("Invalid transition: "
                    + state + " -> " + next);
        }
    }

    public ElevatorState getState() {
        return state;
    }
}

// QUESTION 2: STRATEGY PATTERN

interface ElevatorStrategy {
    int selectFloor(int currentFloor, int requestedFloor);
}

class NearestFloorStrategy implements ElevatorStrategy {
    public int selectFloor(int currentFloor, int requestedFloor) {
        System.out.println("Using nearest floor strategy.");
        return requestedFloor;
    }
}

class UpwardPriorityStrategy implements ElevatorStrategy {
    public int selectFloor(int currentFloor, int requestedFloor) {
        System.out.println("Using upward priority strategy.");
        return requestedFloor;
    }
}

class ElevatorController {
    private ElevatorStrategy strategy;

    ElevatorController(ElevatorStrategy strategy) {
        this.strategy = strategy;
    }

    public void handleRequest(int current, int requested) {
        int floor = strategy.selectFloor(current, requested);
        System.out.println("Selected floor: " + floor);
    }
}

// QUESTION 3: OBSERVER PATTERN

interface ElevatorObserver {
    void update(String event);
}

class PassengerNotification implements ElevatorObserver {
    public void update(String event) {
        System.out.println("Passenger notification: " + event);
    }
}

class ElevatorEventPublisher {
    private List<ElevatorObserver> observers = new ArrayList<>();

    public void subscribe(ElevatorObserver observer) {
        observers.add(observer);
    }

    public void unsubscribe(ElevatorObserver observer) {
        observers.remove(observer);
    }

    public void publish(String event) {
        for (ElevatorObserver observer : observers) {
            observer.update(event);
        }
    }
}

// QUESTION 4: COMMAND PATTERN

interface ElevatorCommand {
    void execute();
}

class FloorRequestCommand implements ElevatorCommand {
    private int floor;

    FloorRequestCommand(int floor) {
        this.floor = floor;
    }

    public void execute() {
        System.out.println("Executing request for floor " + floor);
    }
}

// CHAIN OF RESPONSIBILITY

abstract class RequestHandler {
    protected RequestHandler next;

    public void setNext(RequestHandler next) {
        this.next = next;
    }

    abstract boolean handle(int floor);
}

class FloorValidationHandler extends RequestHandler {
    public boolean handle(int floor) {
        if (floor < 0 || floor > 10) {
            System.out.println("Invalid floor request.");
            return false;
        }

        System.out.println("Floor request validated.");

        if (next != null) {
            return next.handle(floor);
        }

        return true;
    }
}

class MaintenanceHandler extends RequestHandler {
    public boolean handle(int floor) {
        System.out.println("Maintenance check completed.");

        if (next != null) {
            return next.handle(floor);
        }

        return true;
    }
}

// MAIN CLASS

public class Main {
    public static void main(String[] args) {

        System.out.println("SMART ELEVATOR MANAGEMENT SYSTEM");
        System.out.println("================================");

        // 1. State machine
        System.out.println("\n1. ELEVATOR STATE MACHINE");

        System.out.println(
                "Four Boolean flags produce "
                + (int) Math.pow(2, 4) + " combinations.");

        Elevator elevator = new Elevator();

        elevator.changeState(ElevatorState.MOVING);
        elevator.changeState(ElevatorState.DOOR_OPEN);
        elevator.changeState(ElevatorState.IDLE);
        elevator.changeState(ElevatorState.EMERGENCY);
        elevator.changeState(ElevatorState.MOVING);

        // 2. Strategy pattern
        System.out.println("\n2. ELEVATOR STRATEGY");

        ElevatorController controller =
                new ElevatorController(new NearestFloorStrategy());

        controller.handleRequest(2, 7);

        // 3. Observer pattern
        System.out.println("\n3. OBSERVER EVENTS");

        ElevatorEventPublisher publisher =
                new ElevatorEventPublisher();

        PassengerNotification passenger =
                new PassengerNotification();

        publisher.subscribe(passenger);

        publisher.publish("Elevator reached floor 5.");
        publisher.publish("Emergency alert received.");

        // 4. Command pattern
        System.out.println("\n4. COMMAND PATTERN");

        ElevatorCommand command =
                new FloorRequestCommand(5);

        command.execute();

        // Chain of Responsibility
        System.out.println("\n5. REQUEST VALIDATION CHAIN");

        RequestHandler first = new FloorValidationHandler();
        RequestHandler second = new MaintenanceHandler();

        first.setNext(second);

        first.handle(5);
        first.handle(15);

        // 5. Functional interfaces and lambdas
        System.out.println("\n6. FUNCTIONAL INTERFACES");

        Predicate<Integer> validFloor =
                floor -> floor >= 0 && floor <= 10;

        Function<Integer, String> floorMessage =
                floor -> "Requested floor: " + floor;

        Consumer<String> display =
                message -> System.out.println(message);

        Supplier<Integer> currentFloor =
                () -> 3;

        int floor = currentFloor.get();

        System.out.println("Current floor: " + floor);
        System.out.println("Is floor valid: "
                + validFloor.test(5));

        display.accept(floorMessage.apply(5));

        // 6. Java Streams
        System.out.println("\n7. JAVA STREAMS");

        List<Integer> requests =
                Arrays.asList(2, 5, 12, 7, 15, 3);

        System.out.println("Valid elevator requests:");

        Stream<Integer> requestStream = requests.stream()
                .filter(validFloor)
                .map(request -> request);

        // Stream operations are lazy until a terminal operation.
        requestStream.forEach(
                request -> System.out.println("Floor: " + request));

        System.out.println(
                "Stream processing completed.");

        System.out.println(
                "Parallel streams should be used carefully "
                + "when requests share elevator state.");
    }
}
