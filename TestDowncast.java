abstract class Transport {
    String name, destination;
    Transport(String n, String d) { name = n; destination = d; }
    abstract void book();
}

class Bus extends Transport {
    Bus(String n, String d) { super(n, d); }
    void book() { System.out.println("Bus Ticket Booked for " + name); }
    void busOnlyMethod() { System.out.println("Bus-specific method called!"); }
}

class Train extends Transport {
    Train(String n, String d) { super(n, d); }
    void book() { System.out.println("Train Ticket Booked for " + name); }
}

public class TestDowncast {
    public static void main(String[] args) {
        Transport t1 = new Bus("Pavi", "Chennai");
        Transport t2 = new Train("Arun", "Delhi");

        // Safe downcasting
        if (t1 instanceof Bus) {
            Bus b = (Bus) t1;
            b.busOnlyMethod(); // Works fine
        }

        // Unsafe downcasting check
        if (t2 instanceof Bus) {
            Bus b = (Bus) t2; // This block won't execute
            b.busOnlyMethod();
        } else {
            System.out.println("t2 is not a Bus. Cannot downcast!");
        }
    }
}

