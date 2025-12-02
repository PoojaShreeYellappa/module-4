// Base class Account
class Account {
    // Account number should never change
    private final String accountNumber;

    // Constructor to initialize account number
    Account(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    // Getter for account number
    public String getAccountNumber() {
        return accountNumber;
    }

    // bankPolicy() should not be overridden
    public final void bankPolicy() {
        System.out.println("Follow standard banking policies.");
    }
}

// Subclass SavingsAccount
class SavingsAccount extends Account {
    private double balance;

    SavingsAccount(String accountNumber, double balance) {
        super(accountNumber);
        this.balance = balance;
    }

    void deposit(double amount) {
        balance += amount;
        System.out.println(amount + " deposited. Balance: " + balance);
    }

    void withdraw(double amount) {
        if(amount <= balance) {
            balance -= amount;
            System.out.println(amount + " withdrawn. Balance: " + balance);
        } else {
            System.out.println("Insufficient balance.");
        }
    }
}

// Subclass CurrentAccount
class CurrentAccount extends Account {
    private double balance;

    CurrentAccount(String accountNumber, double balance) {
        super(accountNumber);
        this.balance = balance;
    }

    void deposit(double amount) {
        balance += amount;
        System.out.println(amount + " deposited. Balance: " + balance);
    }
}

// Final class CentralBankRules
final class CentralBankRules {
    void displayRules() {
        System.out.println("All banks must follow RBI regulations.");
    }
}

// Main class
public class BankSystem {
    public static void main(String[] args) {
        SavingsAccount sa = new SavingsAccount("SA12345", 1000);
        System.out.println("Savings Account Number: " + sa.getAccountNumber());
        sa.deposit(500);
        sa.withdraw(200);
        sa.bankPolicy();

        System.out.println();

        CurrentAccount ca = new CurrentAccount("CA98765", 5000);
        System.out.println("Current Account Number: " + ca.getAccountNumber());
        ca.deposit(1000);
        ca.bankPolicy();

        System.out.println();

        CentralBankRules rules = new CentralBankRules();
        rules.displayRules();
    }
}
