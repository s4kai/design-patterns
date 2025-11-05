package structural.adapter;

public class NotificatorEmail implements Notificator {
    @Override
    public void send(String message, String recipient) {
        System.out.println("Enviando EMAIL para " + recipient + ": " + message);
    }
}
