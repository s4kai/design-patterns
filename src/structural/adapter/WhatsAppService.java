package structural.adapter;

public class WhatsAppService {
    public void sendMessage(String phoneNumber, String text) {
        System.out.println("Mensagem via WHATSAPP para " + phoneNumber + ": " + text);
    }
}