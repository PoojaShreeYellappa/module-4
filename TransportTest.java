// Base class
class Transport {
    void move() {
        System.out.println("Transport is moving.");
    }
}

// Bus subclass
class Bus extends Transport {
    void carryPassengers() {
        System.out.println("Bus is carrying passengers.");
    }
}

// Truck subclass
class Truck extends Transport {
    void carryGoods() {
        System.out.println("Truck is carrying goods.");
    }
}

// Main class
public class TransportTest {
    public static void main(String[] args) {
        // Create a Bus object
        Bus bus = new Bus();
        bus.move();               // inherited method from Transport
        bus.carryPassengers();    // Bus specific method

        System.out.println(); // empty line

        // Create a Truck object
        Truck truck = new Truck();
        truck.move();            // inherited method from Transport
        truck.carryGoods();      // Truck specific method
    }
}
