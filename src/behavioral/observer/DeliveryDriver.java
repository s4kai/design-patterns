package behavioral.observer;

public class DeliveryDriver implements Observer {
    private final String name;
    
    public DeliveryDriver(String name) {
        this.name = name;
    }
    
    @Override
    public void update(String status, String orderId) {
        if (status.contains("pronto") || status.contains("saiu")) {
            System.out.println("🚗 Entregador " + name + " foi notificado: Pedido " + orderId + " - " + status);
        }
    }
}