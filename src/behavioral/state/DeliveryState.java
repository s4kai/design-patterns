package behavioral.state;

public class DeliveryState implements OrderState {
    @Override
    public void processOrder(Order order) {
        System.out.println("📦 Pedido entregue com sucesso!");
        order.setState(new DeliveredState());
    }
    
    @Override
    public void cancelOrder(Order order) {
        System.out.println("🚫 Não é possível cancelar - pedido em rota");
    }
    
    @Override
    public String getStatus() {
        return "Saiu para entrega";
    }
}