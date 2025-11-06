package behavioral.state;

public class PendingState implements OrderState {
    @Override
    public void processOrder(Order order) {
        System.out.println("✅ Pedido confirmado! Preparando...");
        order.setState(new PreparingState());
    }
    
    @Override
    public void cancelOrder(Order order) {
        System.out.println("❌ Pedido cancelado");
        order.setState(new CancelledState());
    }
    
    @Override
    public String getStatus() {
        return "Aguardando confirmação";
    }
}