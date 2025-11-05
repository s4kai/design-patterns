package structural.adapter;

public class WhatsAppAdapter implements Notificator {
    private final WhatsAppService whatsAppService;

    public WhatsAppAdapter(WhatsAppService whatsAppService) {
        this.whatsAppService = whatsAppService;
    }

    @Override
    public void send(String mensagem, String destinatario) {
        // Adapta a chamada para o formato do serviço externo
        whatsAppService.sendMessage(destinatario, mensagem);
    }
}