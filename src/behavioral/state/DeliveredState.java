package behavioral.state;

public class DeliveredState implements OrderState {
    @Override
    public void processOrder(Order order) {
        System.out.println("✨ Pedido já foi entregue!");
    }
    
    @Override
    public void cancelOrder(Order order) {
        System.out.println("🚫 Não é possível cancelar - pedido já entregue");
    }
    
    @Override
    public String getStatus() {
        return "Entregue";
    }
}