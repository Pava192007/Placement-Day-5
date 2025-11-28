import java.util.*;

abstract class Payment {
    String customerName;

    Payment(String name) {
        this.customerName = name;
        System.out.println("Payment initiated for: " + customerName);
    }

    abstract void pay();
    abstract void receipt();
}

class UpiPayment extends Payment {

    UpiPayment(String name) {
        super(name); 
    }

    void pay() {
        System.out.println("Payment done using UPI");
    }

    void receipt() {
        System.out.println("UPI Payment receipt generated.");
    }
}

class CardPayment extends Payment {

    CardPayment(String name) {
        super(name);
    }

    void pay() {
        System.out.println("Payment done using Credit/Debit Card");
    }

    void receipt() {
        System.out.println("Card Payment receipt generated.");
    }
}

public class PayWays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your Name:");
        String name = sc.nextLine();

        System.out.println("Choose Payment Method:");
        System.out.println("1. UPI\n2. Card");
        int choice = sc.nextInt();

        Payment p = null;

        switch (choice) {
            case 1:
                p = new UpiPayment(name);
                break;
            case 2:
                p = new CardPayment(name);
                break;
            default:
                System.out.println("Invalid choice");
                System.exit(0);
        }

        System.out.println("\nProcessing...\n");

        p.pay();
        p.receipt();
        sc.close();
    }
}
