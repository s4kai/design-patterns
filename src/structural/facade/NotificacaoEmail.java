package structural.facade;

public class NotificacaoEmail {
    public void enviar(String email, String transacao) {
        System.out.println("Email enviado para " + email + " - Transação: " + transacao);
    }
}