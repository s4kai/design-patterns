package structural.decorator;

public class SlackDecorator extends NotificationDecorator {
    private final String channel;
    
    public SlackDecorator(Notification notification, String channel) {
        super(notification);
        this.channel = channel;
    }
    
    @Override
    public void send(String message) {
        super.send(message);
        System.out.println("Slack #" + channel + ": " + message);
    }
}