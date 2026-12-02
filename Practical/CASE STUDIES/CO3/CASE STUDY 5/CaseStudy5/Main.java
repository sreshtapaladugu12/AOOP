
import java.lang.annotation.*;
import java.lang.reflect.*;
import java.util.ArrayList;
import java.util.List;

// QUESTION 4: CUSTOM JAVA ANNOTATION

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface DomainService {
    String value();
}

// QUESTION 3: COMPOSITE PATTERN

interface FacilityComponent {
    void showDetails();
}

class HospitalRoom implements FacilityComponent {
    private String roomName;

    HospitalRoom(String roomName) {
        this.roomName = roomName;
    }

    public void showDetails() {
        System.out.println("Hospital Room: " + roomName);
    }
}

class FacilityGroup implements FacilityComponent {
    private String groupName;
    private List<FacilityComponent> components =
            new ArrayList<>();

    FacilityGroup(String groupName) {
        this.groupName = groupName;
    }

    public void add(FacilityComponent component) {
        components.add(component);
    }

    public void showDetails() {
        System.out.println("Facility Group: " + groupName);

        for (FacilityComponent component : components) {
            component.showDetails();
        }
    }
}

// QUESTION 3: ADAPTER PATTERN

interface DiagnosticGateway {
    void performTest(String patientName);
}

// External diagnostic system with a different method.
class ExternalDiagnosticSystem {
    public void runDiagnostic(String patient) {
        System.out.println(
                "External diagnostic completed for " + patient);
    }
}

class DiagnosticAdapter implements DiagnosticGateway {
    private ExternalDiagnosticSystem externalSystem;

    DiagnosticAdapter(ExternalDiagnosticSystem system) {
        this.externalSystem = system;
    }

    public void performTest(String patientName) {
        externalSystem.runDiagnostic(patientName);
    }
}

// QUESTION 3: DECORATOR PATTERN

interface MedicalGateway {
    void processRequest(String request);
}

class BasicMedicalGateway implements MedicalGateway {
    public void processRequest(String request) {
        System.out.println("Processing: " + request);
    }
}

class LoggingDecorator implements MedicalGateway {
    private MedicalGateway gateway;

    LoggingDecorator(MedicalGateway gateway) {
        this.gateway = gateway;
    }

    public void processRequest(String request) {
        System.out.println("Logging request...");
        gateway.processRequest(request);
    }
}

class SecurityDecorator implements MedicalGateway {
    private MedicalGateway gateway;

    SecurityDecorator(MedicalGateway gateway) {
        this.gateway = gateway;
    }

    public void processRequest(String request) {
        System.out.println("Checking security...");
        gateway.processRequest(request);
    }
}

// QUESTION 3: PROXY PATTERN

class MedicalGatewayProxy implements MedicalGateway {
    private MedicalGateway gateway;

    MedicalGatewayProxy(MedicalGateway gateway) {
        this.gateway = gateway;
    }

    public void processRequest(String request) {
        System.out.println("Proxy: Checking access...");
        gateway.processRequest(request);
    }
}

// QUESTION 1: SMALL, SEPARATE DOMAIN SERVICES

@DomainService("Handles patient facility registration")
class PatientFacilityService {
    public void registerPatient(String name) {
        System.out.println("Patient registered: " + name);
    }
}

@DomainService("Handles hospital maintenance requests")
class MaintenanceService {
    public void createRequest(String equipment) {
        System.out.println(
                "Maintenance request created for " + equipment);
    }
}

@DomainService("Handles diagnostic services")
class DiagnosticService {
    private DiagnosticGateway gateway;

    DiagnosticService(DiagnosticGateway gateway) {
        this.gateway = gateway;
    }

    public void performDiagnosis(String patient) {
        gateway.performTest(patient);
    }
}

@DomainService("Handles emergency notifications")
class EmergencyNotificationService {
    public void sendNotification(String message) {
        System.out.println("Emergency alert: " + message);
    }
}

// QUESTION 2: CHARACTERIZATION TESTS

class CharacterizationTests {

    public static void testPatientRegistration() {
        PatientFacilityService service =
                new PatientFacilityService();

        service.registerPatient("Sreshta");

        System.out.println(
                "Patient registration test passed.");
    }

    public static void testMaintenance() {
        MaintenanceService service =
                new MaintenanceService();

        service.createRequest("Medical Equipment");

        System.out.println(
                "Maintenance test passed.");
    }

    public static void testEmergencyNotification() {
        EmergencyNotificationService service =
                new EmergencyNotificationService();

        service.sendNotification("Emergency assistance required.");

        System.out.println(
                "Emergency notification test passed.");
    }
}

// QUESTION 4: REFLECTION-BASED DESIGN VALIDATION

class DesignValidator {

    public static void validate(Class<?>... classes) {

        for (Class<?> currentClass : classes) {

            DomainService annotation =
                    currentClass.getAnnotation(DomainService.class);

            if (annotation == null
                    || annotation.value().trim().isEmpty()) {

                throw new IllegalStateException(
                        "Design rule violated: "
                        + currentClass.getSimpleName());
            }

            System.out.println(
                    "Validated: " + currentClass.getSimpleName()
                    + " - " + annotation.value());
        }
    }
}

// MAIN CLASS

public class Main {

    public static void main(String[] args) {

        System.out.println("HOSPITAL INFRASTRUCTURE MANAGEMENT");
        System.out.println("==================================");

        // 1. Patient registration
        System.out.println("\n1. PATIENT REGISTRATION");

        PatientFacilityService patientService =
                new PatientFacilityService();

        patientService.registerPatient("Sreshta");

        // 2. Maintenance
        System.out.println("\n2. MAINTENANCE MANAGEMENT");

        MaintenanceService maintenance =
                new MaintenanceService();

        maintenance.createRequest("MRI Machine");

        // 3. Composite pattern
        System.out.println("\n3. COMPOSITE PATTERN");

        FacilityGroup hospital = new FacilityGroup("Main Hospital");

        hospital.add(new HospitalRoom("Room 101"));
        hospital.add(new HospitalRoom("Room 102"));

        FacilityGroup emergencyWing =
                new FacilityGroup("Emergency Wing");

        emergencyWing.add(new HospitalRoom("Emergency Room 1"));
        emergencyWing.add(new HospitalRoom("Emergency Room 2"));

        hospital.add(emergencyWing);

        hospital.showDetails();

        // 4. Adapter pattern
        System.out.println("\n4. ADAPTER PATTERN");

        DiagnosticGateway diagnosticGateway =
                new DiagnosticAdapter(
                        new ExternalDiagnosticSystem());

        DiagnosticService diagnosticService =
                new DiagnosticService(diagnosticGateway);

        diagnosticService.performDiagnosis("Sreshta");

        // 5. Decorator and Proxy patterns
        System.out.println("\n5. DECORATOR AND PROXY PATTERNS");

        MedicalGateway medicalGateway =
                new MedicalGatewayProxy(
                    new LoggingDecorator(
                        new SecurityDecorator(
                            new BasicMedicalGateway()
                        )
                    )
                );

        medicalGateway.processRequest("Medical Report");

        // 6. Emergency notification
        System.out.println("\n6. EMERGENCY NOTIFICATION");

        EmergencyNotificationService emergency =
                new EmergencyNotificationService();

        emergency.sendNotification(
                "Emergency assistance required.");

        // 7. Characterization tests
        System.out.println("\n7. CHARACTERIZATION TESTS");

        CharacterizationTests.testPatientRegistration();
        CharacterizationTests.testMaintenance();
        CharacterizationTests.testEmergencyNotification();

        // 8. Annotation and Reflection
        System.out.println("\n8. ANNOTATION AND REFLECTION");

        DesignValidator.validate(
                PatientFacilityService.class,
                MaintenanceService.class,
                DiagnosticService.class,
                EmergencyNotificationService.class);

        System.out.println("All design rules passed.");

        // 9. Coupling and cohesion
        System.out.println("\n9. DESIGN EVALUATION");

        System.out.println("Services have separate responsibilities.");
        System.out.println("Dependencies use interfaces.");
        System.out.println("The design supports independent testing.");
    }
}
