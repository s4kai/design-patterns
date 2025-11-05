package structural.adapter;

public class Main {
    public static void main(String[] args) {
        Notificator email = new NotificatorEmail();
        Notificator sms = new NotificatorSMS();

        // Serviço externo adaptado
        WhatsAppService servicoWhats = new WhatsAppService();
        Notificator whatsApp = new WhatsAppAdapter(servicoWhats);

        // Todos usam a mesma interface!
        email.send("Bem-vindo ao sistema!", "user@email.com");
        sms.send("Seu código é 1234", "+5511999999999");
        whatsApp.send("Promoção exclusiva!", "+5511888888888");
    }
}
