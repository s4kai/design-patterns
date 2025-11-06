package behavioral.observer;

public class Customer implements Observer {
    private final String name;
    
    public Customer(String name) {
        this.name = name;
    }
    
    @Override
    public void update(String status, String orderId) {
        System.out.println("📱 " + name + " recebeu notificação: Pedido " + orderId + " - " + status);
    }
}