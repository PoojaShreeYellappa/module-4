class Transport {
    void deliver() {
        System.out.println("Transport is delivering goods.");
    }
}

class Truck extends Transport {
    @Override
    void deliver() {
        System.out.println("Truck is delivering goods by road.");
    }
}

class Ship extends Transport {
    @Override
    void deliver() {
        System.out.println("Ship is delivering goods by sea.");
    }
}

class Airplane extends Transport {
    @Override
    void deliver() {
        System.out.println("Airplane is delivering goods by air.");
    }
}

public class LogisticsApp {
    public static void main(String[] args) {
        Transport t1 = new Truck();
        Transport t2 = new Ship();
        Transport t3 = new Airplane();

        t1.deliver(); // Truck's deliver() executes
        t2.deliver(); // Ship's deliver() executes
        t3.deliver(); // Airplane's deliver() executes
    }
}
