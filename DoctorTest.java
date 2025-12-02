// Base class
class Doctor {
    void consultationFee() {
        System.out.println("Doctor's consultation fee is not defined.");
    }
}

// Subclass Dentist
class Dentist extends Doctor {
    @Override
    void consultationFee() {
        System.out.println("Dentist's consultation fee: $50");
    }
}

// Subclass Cardiologist
class Cardiologist extends Doctor {
    @Override
    void consultationFee() {
        System.out.println("Cardiologist's consultation fee: $100");
    }
}

// Subclass Surgeon
class Surgeon extends Doctor {
    @Override
    void consultationFee() {
        System.out.println("Surgeon's consultation fee: $150");
    }
}

// Main class
public class DoctorTest {
    public static void main(String[] args) {
        // Create Dentist object
        Dentist dentist = new Dentist();
        dentist.consultationFee();

        // Create Cardiologist object
        Cardiologist cardiologist = new Cardiologist();
        cardiologist.consultationFee();

        // Create Surgeon object
        Surgeon surgeon = new Surgeon();
        surgeon.consultationFee();
    }
}
