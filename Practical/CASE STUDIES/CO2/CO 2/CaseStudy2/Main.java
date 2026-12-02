
abstract class BankAccount {
    protected String accountNumber;
    protected double balance;

    BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    public abstract void deposit(double amount);
}

// Only accounts that support withdrawal implement this interface.
interface Withdrawable {
    void withdraw(double amount);
}

class SavingsAccount extends BankAccount implements Withdrawable {

    SavingsAccount(String number, double balance) {
        super(number, balance);
    }

    public void deposit(double amount) {
        if (amount <= 0)
            throw new IllegalArgumentException("Invalid deposit");
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= 0 || amount > balance)
            throw new IllegalArgumentException("Invalid withdrawal");
        balance -= amount;
    }
}

class CurrentAccount extends BankAccount implements Withdrawable {
    private double overdraftLimit;

    CurrentAccount(String number, double balance, double limit) {
        super(number, balance);
        overdraftLimit = limit;
    }

    public void deposit(double amount) {
        if (amount <= 0)
            throw new IllegalArgumentException("Invalid deposit");
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= 0 || amount > balance + overdraftLimit)
            throw new IllegalArgumentException("Limit exceeded");
        balance -= amount;
    }
}

class FixedDepositAccount extends BankAccount {

    FixedDepositAccount(String number, double balance) {
        super(number, balance);
    }

    public void deposit(double amount) {
        if (amount <= 0)
            throw new IllegalArgumentException("Invalid deposit");
        balance += amount;
    }
}

public class Main {
    public static void main(String[] args) {

        BankAccount savings =
            new SavingsAccount("SA101", 10000);

        BankAccount current =
            new CurrentAccount("CA101", 15000, 5000);

        BankAccount fixedDeposit =
            new FixedDepositAccount("FD101", 20000);

        BankAccount[] accounts = {
            savings, current, fixedDeposit
        };

        System.out.println("ONLINE BANKING SYSTEM");

        for (BankAccount account : accounts) {
            account.deposit(1000);
            System.out.println(
                "Account balance: " + account.getBalance()
            );
        }

        Withdrawable savingsWithdrawal =
            (Withdrawable) savings;
        savingsWithdrawal.withdraw(2000);

        Withdrawable currentWithdrawal =
            (Withdrawable) current;
        currentWithdrawal.withdraw(3000);

        System.out.println("\nAfter withdrawals:");
        System.out.println(
            "Savings: " + savings.getBalance()
        );
        System.out.println(
            "Current: " + current.getBalance()
        );
        System.out.println(
            "Fixed Deposit: " + fixedDeposit.getBalance()
        );
    }
}
