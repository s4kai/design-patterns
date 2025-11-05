package structural.decorator;

public record EmailNotification(String email) implements Notification {

    @Override
    public void send(String message) {
        System.out.println("Email para " + email + ": " + message);
    }
}