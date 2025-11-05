package structural.decorator;

public class SMSDecorator extends NotificationDecorator {
    private final String phone;
    
    public SMSDecorator(Notification notification, String phone) {
        super(notification);
        this.phone = phone;
    }
    
    @Override
    public void send(String message) {
        super.send(message);
        System.out.println("SMS para " + phone + ": " + message);
    }
}