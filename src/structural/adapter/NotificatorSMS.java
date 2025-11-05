package structural.adapter;

public class NotificatorSMS implements Notificator {
    @Override
    public void send(String message, String recipient) {
        System.out.println("Enviando SMS para " + recipient + ": " + message);
    }
}