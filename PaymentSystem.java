// Parent class
abstract class Payment {
    abstract void pay(double amount);
}

// Subclass CreditCardPayment
class CreditCardPayment extends Payment {
    @Override
    void pay(double amount) {
        System.out.println("Paid $" + amount + " using Credit Card.");
    }
}

// Subclass UPIPayment
class UPIPayment extends Payment {
    @Override
    void pay(double amount) {
        System.out.println("Paid $" + amount + " using UPI.");
    }
}

// Subclass NetBankingPayment
class NetBankingPayment extends Payment {
    @Override
    void pay(double amount) {
        System.out.println("Paid $" + amount + " using Net Banking.");
    }
}

// Main class
public class PaymentSystem {
    public static void main(String[] args) {
        // Polymorphic array of Payment references
        Payment[] payments = new Payment[3];

        payments[0] = new CreditCardPayment();
        payments[1] = new UPIPayment();
        payments[2] = new NetBankingPayment();

        // Process all payments
        double[] amounts = {100.0, 50.0, 200.0};
        for (int i = 0; i < payments.length; i++) {
            payments[i].pay(amounts[i]); // Calls the overridden method
        }
    }
}
