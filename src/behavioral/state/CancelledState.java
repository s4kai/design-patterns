package behavioral.state;

public class CancelledState implements OrderState {
    @Override
    public void processOrder(Order order) {
        System.out.println("🚫 Pedido cancelado - não pode ser processado");
    }
    
    @Override
    public void cancelOrder(Order order) {
        System.out.println("❌ Pedido já está cancelado");
    }
    
    @Override
    public String getStatus() {
        return "Cancelado";
    }
}