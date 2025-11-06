package behavioral.observer;

public class Restaurant implements Observer {
    private final String name;
    
    public Restaurant(String name) {
        this.name = name;
    }
    
    @Override
    public void update(String status, String orderId) {
        System.out.println("🍽️  " + name + " foi notificado: Pedido " + orderId + " - " + status);
    }
}