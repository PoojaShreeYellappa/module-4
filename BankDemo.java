// Bank interface
interface Bank {
    double rateOfInterest(); // abstract method
}

// SBI class implementing Bank
class SBI implements Bank {
    @Override
    public double rateOfInterest() {
        return 7.5; // SBI interest rate
    }
}

// HDFC class implementing Bank
class HDFC implements Bank {
    @Override
    public double rateOfInterest() {
        return 8.0; // HDFC interest rate
    }
}

// Main class
public class BankDemo {
    public static void main(String[] args) {
        // Create objects of SBI and HDFC
        Bank sbi = new SBI();
        Bank hdfc = new HDFC();

        // Display interest rates
        System.out.println("SBI Interest Rate: " + sbi.rateOfInterest() + "%");
        System.out.println("HDFC Interest Rate: " + hdfc.rateOfInterest() + "%");
    }
}
