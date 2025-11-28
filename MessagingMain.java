interface Sender {
    void send(String msg);
}

interface Receiver {
    void receive(String msg);
}

class EmailService implements Sender, Receiver {
    public void send(String msg) {
        System.out.println("Email Sent: " + msg);
    }
    public void receive(String msg) {
        System.out.println("Email Received: " + msg);
    }
}

class SMSService implements Sender {
    public void send(String msg) {
        System.out.println("SMS Sent: " + msg);
    }
}

public class MessagingMain {
    public static void main(String[] args) {
        Sender sender;
        Receiver receiver;

        System.out.println("Testing Email Service:");
        EmailService email = new EmailService();
        email.send("Hello from Email!");
        email.receive("Reply from Email!");

        System.out.println("\nTesting SMS Service:");
        SMSService sms = new SMSService();
        sms.send("Hello from SMS!");
    }
}
