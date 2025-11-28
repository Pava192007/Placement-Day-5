abstract class Transport {
    String name, destination;

    Transport(String n, String d) {
        name = n;
        destination = d;
    }

    abstract void book();
}

class Bus extends Transport {
    Bus(String n, String d) { super(n, d); }
    void book() {
        System.out.println("Bus Ticket Booked for " + name + " to " + destination);
    }
}

class Train extends Transport {
    Train(String n, String d) { super(n, d); }
    void book() {
        System.out.println("Train Ticket Booked for " + name + " to " + destination);
    }
}

class Flight extends Transport {
    Flight(String n, String d) { super(n, d); }
    void book() {
        System.out.println("Flight Ticket Booked for " + name + " to " + destination);
    }
}

public class TravelBooking {
    public static void main(String[] args) {

        // Automatic list of bookings
        String[][] bookings = {
            {"Pavi", "Chennai", "1"},
            {"Arun", "Bangalore", "2"},
            {"Meera", "Delhi", "3"},
            {"Ravi", "Mumbai", "1"},
            {"Anita", "Kolkata", "2"}
        };

        for (String[] b : bookings) {
            String name = b[0];
            String dest = b[1];
            int ch = Integer.parseInt(b[2]);

            Transport t;
            switch (ch) {
                case 1: t = new Bus(name, dest); break;
                case 2: t = new Train(name, dest); break;
                case 3: t = new Flight(name, dest); break;
                default: t = new Flight(name, dest); break;
            }

            t.book();
        }
    }
}
