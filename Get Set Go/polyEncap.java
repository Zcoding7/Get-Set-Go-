class Notification {
    private String message;

    private String recipient;

    public Notification(String message, String recipient) {
        this.message = message;
        this.recipient = recipient;
    }
}
//getter methods
public String getMessage() {
    return message;
}
public String getRecipient() {
    return recipient;
}
public void setMessage(String message) {
    if (message != null && !message.isEmpty()) {
        this.message = message;
    } else {
        System.out.println("Invalid Message");
    }
}
public void send() {
    System.out.println("Sending notification.... " +recipient );
}
class EmailNotification extends Notification {
    public EmailNotification(String message, String recipient) {
        super(message, recipient);
    }
    @Override
    public void send() {
        System.out.println("Sending email notification to " + getRecipient() + " with message: " + getMessage());
    }
}
class SMSNotification extends Notification {
    public SMSNotification(String message, String recipient) {
        super(message, recipient);
    }
    @Override
    public void send() {
        System.out.println("Sending SMS notification to " + getRecipient() + " with message: " + getMessage());
    }
}
public class polyEncap {
    public static void main(String[] args) {
        Notification n1 = new EmailNotification("Hello, you have a new email!", "Z@gmail.com");
        Notification n2 = new SMSNotification("Hi, you have a new message!", "123-456-7890");
        n1.send();
        n2.send();
    }
}