
import java.util.ArrayList;
import java.util.List;

// Strategy Pattern
interface PaymentStrategy {
    void pay(double amount);
}

class CardPayment implements PaymentStrategy {
    public void pay(double amount) {
        System.out.println("Paid Rs." + amount + " using Card");
    }
}

class UpiPayment implements PaymentStrategy {
    public void pay(double amount) {
        System.out.println("Paid Rs." + amount + " using UPI");
    }
}

// Factory Pattern
class PaymentFactory {
    public static PaymentStrategy createPayment(String type) {

        if (type.equalsIgnoreCase("card")) {
            return new CardPayment();
        } else if (type.equalsIgnoreCase("upi")) {
            return new UpiPayment();
        }

        throw new IllegalArgumentException(
                "Invalid payment method");
    }
}

// Observer Pattern
interface Observer {
    void update(String message);
}

class PatientNotification implements Observer {
    private String patientName;

    PatientNotification(String patientName) {
        this.patientName = patientName;
    }

    public void update(String message) {
        System.out.println(
                "Notification to " + patientName + ": " + message);
    }
}

class AppointmentService {
    private List<Observer> observers = new ArrayList<>();

    public void addObserver(Observer observer) {
        observers.add(observer);
    }

    public void scheduleAppointment(String patientName) {
        System.out.println(
                "Appointment scheduled for " + patientName);

        for (Observer observer : observers) {
            observer.update("Your appointment has been confirmed.");
        }
    }
}

// Separate class for patient registration
class PatientRegistration {
    public void registerPatient(String name) {
        System.out.println("Patient registered: " + name);
    }
}

// Billing service depends on the payment interface.
class BillingService {
    private PaymentStrategy paymentStrategy;

    BillingService(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void generateBill(double amount) {
        System.out.println("Generating hospital bill...");
        paymentStrategy.pay(amount);
    }
}

public class Main {
    public static void main(String[] args) {

        System.out.println("HOSPITAL MANAGEMENT SYSTEM");
        System.out.println("--------------------------");

        // Patient registration
        PatientRegistration registration =
                new PatientRegistration();

        registration.registerPatient("Sreshta");

        System.out.println();

        // Appointment and notification
        AppointmentService appointment =
                new AppointmentService();

        appointment.addObserver(
                new PatientNotification("Sreshta"));

        appointment.scheduleAppointment("Sreshta");

        System.out.println();

        // Payment using Factory and Strategy patterns
        PaymentStrategy payment =
                PaymentFactory.createPayment("upi");

        BillingService billing =
                new BillingService(payment);

        billing.generateBill(2500);
    }
}
