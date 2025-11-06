package behavioral.state;

public class PreparingState implements OrderState {
    @Override
    public void processOrder(Order order) {
        System.out.println("🚚 Pedido saiu para entrega!");
        order.setState(new DeliveryState());
    }
    
    @Override
    public void cancelOrder(Order order) {
        System.out.println("⚠️ Cancelamento em preparo - taxa aplicada");
        order.setState(new CancelledState());
    }
    
    @Override
    public String getStatus() {
        return "Preparando pedido";
    }
}