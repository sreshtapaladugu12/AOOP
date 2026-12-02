
import java.util.*;

// QUESTION 1: ADAPTER PATTERN

interface PaymentGateway {
    void pay(double amount);
}

// First external gateway has a different method name.
class GatewayOne {
    public void makePayment(double amount) {
        System.out.println("Gateway One processed Rs." + amount);
    }
}

class GatewayOneAdapter implements PaymentGateway {
    private GatewayOne gateway;

    GatewayOneAdapter(GatewayOne gateway) {
        this.gateway = gateway;
    }

    public void pay(double amount) {
        gateway.makePayment(amount);
    }
}

// Second external gateway uses a different format.
class GatewayTwo {
    public void executeTransaction(String currency, double amount) {
        System.out.println("Gateway Two processed "
                + currency + " " + amount);
    }
}

class GatewayTwoAdapter implements PaymentGateway {
    private GatewayTwo gateway;

    GatewayTwoAdapter(GatewayTwo gateway) {
        this.gateway = gateway;
    }

    public void pay(double amount) {
        gateway.executeTransaction("INR", amount);
    }
}

// QUESTION 2: DECORATOR AND PROXY PATTERNS

interface Transaction {
    void process();
}

class BasicTransaction implements Transaction {
    public void process() {
        System.out.println("Transaction processed.");
    }
}

// Decorator 1: Logging
class LoggingDecorator implements Transaction {
    private Transaction transaction;

    LoggingDecorator(Transaction transaction) {
        this.transaction = transaction;
    }

    public void process() {
        System.out.println("Logging transaction...");
        transaction.process();
    }
}

// Decorator 2: Security
class SecurityDecorator implements Transaction {
    private Transaction transaction;

    SecurityDecorator(Transaction transaction) {
        this.transaction = transaction;
    }

    public void process() {
        System.out.println("Performing security validation...");
        transaction.process();
    }
}

// Proxy controls access to the transaction.
class TransactionProxy implements Transaction {
    private Transaction transaction;

    TransactionProxy(Transaction transaction) {
        this.transaction = transaction;
    }

    public void process() {
        System.out.println("Proxy: Checking transaction access...");
        transaction.process();
    }
}

// QUESTION 3: COMPOSITE PATTERN

interface AccountComponent {
    void showAccount();
}

class BankAccount implements AccountComponent {
    private String name;
    private double balance;

    BankAccount(String name, double balance) {
        this.name = name;
        this.balance = balance;
    }

    public void showAccount() {
        System.out.println(name + " balance: Rs." + balance);
    }
}

class AccountGroup implements AccountComponent {
    private String groupName;
    private List<AccountComponent> accounts = new ArrayList<>();

    AccountGroup(String groupName) {
        this.groupName = groupName;
    }

    public void add(AccountComponent account) {
        accounts.add(account);
    }

    public void showAccount() {
        System.out.println("Account Group: " + groupName);

        for (AccountComponent account : accounts) {
            account.showAccount();
        }
    }
}

// FLYWEIGHT PATTERN
// Shares common currency information.
class Currency {
    private final String code;
    private final String symbol;

    Currency(String code, String symbol) {
        this.code = code;
        this.symbol = symbol;
    }

    public void display() {
        System.out.println(code + " - " + symbol);
    }
}

class CurrencyFactory {
    private static Map<String, Currency> currencies =
            new HashMap<>();

    public static Currency getCurrency(String code) {
        if (!currencies.containsKey(code)) {
            if (code.equals("INR")) {
                currencies.put(code, new Currency("INR", "Rs."));
            } else if (code.equals("USD")) {
                currencies.put(code, new Currency("USD", "$"));
            }
        }

        return currencies.get(code);
    }
}

// BRIDGE PATTERN
interface NotificationChannel {
    void send(String message);
}

class EmailChannel implements NotificationChannel {
    public void send(String message) {
        System.out.println("Email: " + message);
    }
}

class SmsChannel implements NotificationChannel {
    public void send(String message) {
        System.out.println("SMS: " + message);
    }
}

abstract class AccountAlert {
    protected NotificationChannel channel;

    AccountAlert(NotificationChannel channel) {
        this.channel = channel;
    }

    abstract void notifyCustomer();
}

class BalanceAlert extends AccountAlert {
    BalanceAlert(NotificationChannel channel) {
        super(channel);
    }

    public void notifyCustomer() {
        channel.send("Your account balance has changed.");
    }
}

// QUESTION 4: TRANSACTION STATES

enum TransactionState {
    PENDING,
    VALIDATED,
    PROCESSING,
    COMPLETED,
    FAILED,
    CANCELLED
}

class TransactionLifecycle {
    private TransactionState state = TransactionState.PENDING;

    public void moveTo(TransactionState next) {
        boolean valid = false;

        switch (state) {
            case PENDING:
                valid = next == TransactionState.VALIDATED
                        || next == TransactionState.CANCELLED
                        || next == TransactionState.FAILED;
                break;

            case VALIDATED:
                valid = next == TransactionState.PROCESSING
                        || next == TransactionState.CANCELLED
                        || next == TransactionState.FAILED;
                break;

            case PROCESSING:
                valid = next == TransactionState.COMPLETED
                        || next == TransactionState.FAILED;
                break;

            default:
                valid = false;
        }

        if (valid) {
            System.out.println(state + " -> " + next);
            state = next;
        } else {
            System.out.println(
                    "Invalid transition: " + state + " -> " + next);
        }
    }
}

// QUESTION 5: BEHAVIOURAL PATTERNS

// Strategy Pattern: Payment validation
interface ValidationStrategy {
    boolean validate(double amount);
}

class PositiveAmountValidation implements ValidationStrategy {
    public boolean validate(double amount) {
        return amount > 0;
    }
}

// Observer Pattern: Transaction notifications
interface TransactionObserver {
    void update(String message);
}

class CustomerNotification implements TransactionObserver {
    public void update(String message) {
        System.out.println("Customer notification: " + message);
    }
}

// Command Pattern: Audit logging
interface Command {
    void execute();
}

class AuditCommand implements Command {
    private String message;

    AuditCommand(String message) {
        this.message = message;
    }

    public void execute() {
        System.out.println("Audit log: " + message);
    }
}

// Chain of Responsibility: Transaction validation
abstract class ValidationHandler {
    protected ValidationHandler next;

    public void setNext(ValidationHandler next) {
        this.next = next;
    }

    abstract boolean check(double amount);
}

class AmountHandler extends ValidationHandler {
    public boolean check(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid transaction amount.");
            return false;
        }

        if (next != null) {
            return next.check(amount);
        }

        return true;
    }
}

class LimitHandler extends ValidationHandler {
    public boolean check(double amount) {
        if (amount > 100000) {
            System.out.println("Transaction limit exceeded.");
            return false;
        }

        System.out.println("Transaction validation successful.");
        return true;
    }
}

// Mediator Pattern: Dispute processing
class DisputeMediator {
    public void processDispute(String customer) {
        System.out.println(
                "Mediator processing dispute for " + customer);
        System.out.println("Dispute sent to the audit department.");
    }
}

// MAIN CLASS
public class Main {
    public static void main(String[] args) {

        System.out.println("BANKING APPLICATION");
        System.out.println("===================");

        // Adapter demonstration
        System.out.println("\n1. ADAPTER PATTERN");

        PaymentGateway gateway1 =
                new GatewayOneAdapter(new GatewayOne());

        PaymentGateway gateway2 =
                new GatewayTwoAdapter(new GatewayTwo());

        gateway1.pay(5000);
        gateway2.pay(3000);

        // Decorator and Proxy demonstration
        System.out.println("\n2. DECORATOR AND PROXY PATTERNS");

        Transaction transaction =
                new TransactionProxy(
                    new LoggingDecorator(
                        new SecurityDecorator(
                            new BasicTransaction()
                        )
                    )
                );

        transaction.process();

        // Composite demonstration
        System.out.println("\n3. COMPOSITE PATTERN");

        AccountGroup group = new AccountGroup("Customer Accounts");

        group.add(new BankAccount("Savings Account", 25000));
        group.add(new BankAccount("Current Account", 50000));

        group.showAccount();

        // Flyweight demonstration
        System.out.println("\n4. FLYWEIGHT PATTERN");

        Currency inr1 = CurrencyFactory.getCurrency("INR");
        Currency inr2 = CurrencyFactory.getCurrency("INR");

        inr1.display();

        System.out.println(
                "Shared currency object: " + (inr1 == inr2));

        // Bridge demonstration
        System.out.println("\n5. BRIDGE PATTERN");

        AccountAlert emailAlert =
                new BalanceAlert(new EmailChannel());

        AccountAlert smsAlert =
                new BalanceAlert(new SmsChannel());

        emailAlert.notifyCustomer();
        smsAlert.notifyCustomer();

        // Transaction state demonstration
        System.out.println("\n6. TRANSACTION LIFECYCLE");

        System.out.println(
                "Five Boolean flags produce "
                + (int) Math.pow(2, 5) + " combinations.");

        TransactionLifecycle lifecycle =
                new TransactionLifecycle();

        lifecycle.moveTo(TransactionState.VALIDATED);
        lifecycle.moveTo(TransactionState.PROCESSING);
        lifecycle.moveTo(TransactionState.COMPLETED);

        lifecycle.moveTo(TransactionState.FAILED);

        // Behavioural patterns
        System.out.println("\n7. BEHAVIOURAL PATTERNS");

        ValidationStrategy validation =
                new PositiveAmountValidation();

        System.out.println("Payment valid: "
                + validation.validate(5000));

        TransactionObserver observer =
                new CustomerNotification();

        observer.update("Your transaction is completed.");

        Command audit =
                new AuditCommand("Transaction 101 completed");

        audit.execute();

        ValidationHandler first = new AmountHandler();
        ValidationHandler second = new LimitHandler();

        first.setNext(second);
        first.check(5000);

        DisputeMediator mediator = new DisputeMediator();
        mediator.processDispute("Customer 101");
    }
}
