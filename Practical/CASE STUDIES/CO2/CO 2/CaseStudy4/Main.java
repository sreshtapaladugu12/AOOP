
interface PaymentProcessor {
    boolean pay(double amount);
    String getProviderName();
}

// Common contract for all payment methods.
abstract class BasePaymentProcessor
        implements PaymentProcessor {

    public boolean pay(double amount) {

        // Preconditions
        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Payment amount must be positive");
        }

        // Process payment
        boolean result = processPayment(amount);

        // Postcondition
        if (!result) {
            throw new IllegalStateException(
                    "Payment was not successful");
        }

        return true;
    }

    protected abstract boolean processPayment(double amount);
}

class CreditCardProcessor extends BasePaymentProcessor {

    public String getProviderName() {
        return "Credit Card";
    }

    protected boolean processPayment(double amount) {
        System.out.println("Processing credit card payment...");
        return true;
    }
}

class UpiProcessor extends BasePaymentProcessor {

    public String getProviderName() {
        return "UPI";
    }

    protected boolean processPayment(double amount) {
        System.out.println("Processing UPI payment...");
        return true;
    }
}

class NetBankingProcessor extends BasePaymentProcessor {

    public String getProviderName() {
        return "Net Banking";
    }

    protected boolean processPayment(double amount) {
        System.out.println("Processing net banking payment...");
        return true;
    }
}

// Common contract testing for all payment processors.
class PaymentContractTest {

    public static void test(PaymentProcessor processor) {

        System.out.println("\nTesting: "
                + processor.getProviderName());

        // Test valid payment
        boolean result = processor.pay(1000);

        if (result) {
            System.out.println("Valid payment test: PASSED");
        }

        // Test invalid payment
        try {
            processor.pay(0);
            System.out.println("Invalid payment test: FAILED");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid payment test: PASSED");
        }
    }
}

public class Main {

    public static void main(String[] args) {

        PaymentProcessor[] processors = {
            new CreditCardProcessor(),
            new UpiProcessor(),
            new NetBankingProcessor()
        };

        System.out.println("E-COMMERCE PAYMENT SYSTEM");
        System.out.println("-------------------------");

        for (PaymentProcessor processor : processors) {

            PaymentContractTest.test(processor);
        }
    }
}
