class Notification {
    String recipient;
    String message;

    Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    void send() {
        System.out.println("Recipient: " + recipient);
        System.out.println("Message: " + message);
    }
}

class EmailNotification extends Notification {
    String subject;
    boolean attachment;

    EmailNotification(String recipient, String message,
                      String subject, boolean attachment) {

        super(recipient, message);
        this.subject = subject;
        this.attachment = attachment;
    }

    EmailNotification(EmailNotification e) {
        this(e.recipient, e.message, e.subject, e.attachment);
    }

    void send() {
        System.out.println("\nEMAIL NOTIFICATION");
        super.send();
        System.out.println("Subject: " + subject);
        System.out.println("Attachment: " + attachment);
    }
}

class SMSNotification extends Notification {
    String phoneNumber;
    int characterLimit;

    SMSNotification(String recipient, String message,
                    String phone, int limit) {

        super(recipient, message);
        phoneNumber = phone;
        characterLimit = limit;
    }

    SMSNotification(SMSNotification s) {
        this(s.recipient, s.message, s.phoneNumber, s.characterLimit);
    }

    void send() {
        System.out.println("\nSMS NOTIFICATION");
        super.send();
        System.out.println("Phone: " + phoneNumber);

        if (message.length() > characterLimit) {
            System.out.println(
                "Truncated Message: " + message.substring(0, characterLimit)
            );
        }
    }
}

class PushNotification extends Notification {
    String deviceId;
    String priority;

    PushNotification(String recipient, String message,
                     String deviceId, String priority) {

        super(recipient, message);
        this.deviceId = deviceId;
        this.priority = priority;
    }

    PushNotification(PushNotification p) {
        this(p.recipient, p.message, p.deviceId, p.priority);
    }

    void send() {
        System.out.println("\nPUSH NOTIFICATION");
        super.send();
        System.out.println("Device ID: " + deviceId);
        System.out.println("Priority: " + priority);
    }
}

public class Main {
    public static void main(String[] args) {

        String message = "Welcome to our online shopping application";

        EmailNotification email =
            new EmailNotification("Arun", message, "Welcome", true);

        SMSNotification sms =
            new SMSNotification("Arun", message, "9876543210", 20);

        PushNotification push =
            new PushNotification("Arun", message, "DEVICE101", "High");

        email.send();
        sms.send();
        push.send();

        // Copy constructor preserves channel-specific details.
        EmailNotification emailCopy = new EmailNotification(email);
        SMSNotification smsCopy = new SMSNotification(sms);
        PushNotification pushCopy = new PushNotification(push);

        System.out.println("\nSending copied notifications:");

        emailCopy.send();
        smsCopy.send();
        pushCopy.send();
    }
}