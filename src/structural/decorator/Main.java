package structural.decorator;

public class Main {
    public static void main(String[] args) {
        // Notificação básica por email
        Notification notification = new EmailNotification("user@email.com");
        
        // Adicionar SMS para casos críticos
        notification = new SMSDecorator(notification, "(11) 99999-9999");
        
        // Adicionar Slack para equipe
        notification = new SlackDecorator(notification, "alerts");
        
        // Enviar notificação crítica
        notification.send("Sistema fora do ar!");
        
        System.out.println("\n--- Outro exemplo ---");
        
        // Apenas email e Slack
        Notification simpleNotification = new EmailNotification("admin@empresa.com");
        simpleNotification = new SlackDecorator(simpleNotification, "dev-team");
        simpleNotification.send("Deploy realizado com sucesso!");
    }
}