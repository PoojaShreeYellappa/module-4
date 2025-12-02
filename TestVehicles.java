// Simulated package vehicles
interface Vehicle {
    void speed(); // abstract method
}

class Bike implements Vehicle {
    @Override
    public void speed() {
        System.out.println("Bike speed: 80 km/h");
    }
}

class Car implements Vehicle {
    @Override
    public void speed() {
        System.out.println("Car speed: 120 km/h");
    }
}

// Main class to test vehicles
public class TestVehicles {
    public static void main(String[] args) {
        Vehicle bike = new Bike();
        Vehicle car = new Car();

        bike.speed();
        car.speed();
    }
}
