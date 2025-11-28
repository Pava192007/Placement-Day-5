import java.util.*;

abstract class SmartDevice {
    abstract void turnOn();
    abstract void turnOff();
}

class SmartAc extends SmartDevice {
    public void turnOn() {
        System.out.println("The AC is ON");
    }
    public void turnOff() {
        System.out.println("The AC is OFF");
    }
}
class SmartFan extends SmartDevice {
    public void turnOn() {
        System.out.println("The Fan is Spinning");
    }
    public void turnOff() {
        System.out.println("The Fan has Stopped");
    }
}

class SmartLight extends SmartDevice {
    public void turnOn() {
        System.out.println("The Light is ON");
    }
    public void turnOff() {
        System.out.println("The Light is OFF");
    }
}

public class SmartHome {
   public static void main(String[] args) {
    try (Scanner sc = new Scanner(System.in)) {
        System.out.println("Choose Device to Control:");
        System.out.println("1. AC\n2. Fan\n3. Light");
        int choice = sc.nextInt();

        SmartDevice device = null;

        switch (choice) {
            case 1: device = new SmartAc(); break;
            case 2: device = new SmartFan(); break;
            case 3: device = new SmartLight(); break;
            default:
                System.out.println("Invalid choice");
                return;
        }

        System.out.println("\n1. Turn ON\n2. Turn OFF");
        int action = sc.nextInt();

        System.out.println(); 

        if (action == 1) device.turnOn();
        else if (action == 2) device.turnOff();
        else System.out.println("Invalid action");
    } // Scanner automatically closed here
}
}