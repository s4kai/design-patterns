package behavioral.state;

public class Main{
    public static void main(String[] args) {
        System.out.println("🍕 === SISTEMA DE DELIVERY ===\n");
        
        Order order = new Order("#123", "Pizza Margherita + Coca-Cola");
        
        System.out.println("📱 Novo pedido: " + order.getItems());
        System.out.println("Status: " + order.getStatus() + "\n");
        
        // Fluxo normal do pedido
        order.processNext(); // Confirma
        System.out.println("Status: " + order.getStatus() + "\n");
        
        order.processNext(); // Sai para entrega
        System.out.println("Status: " + order.getStatus() + "\n");
        
        order.processNext(); // Entregue
        System.out.println("Status: " + order.getStatus() + "\n");
        
        // Tentativa de cancelar pedido já entregue
        order.cancel();
        
        System.out.println("\n--- EXEMPLO DE CANCELAMENTO ---\n");
        
        Order order2 = new Order("#456", "Hambúrguer + Batata");
        System.out.println("📱 Novo pedido: " + order2.getItems());
        
        order2.processNext(); // Confirma
        order2.cancel(); // Cancela durante preparo
        System.out.println("Status final: " + order2.getStatus());
    }
}