package behavioral.observer;

public class Main {
    public static void main(String[] args) {
        // Criando um pedido de delivery
        DeliveryOrder order = new DeliveryOrder("PED-001");
        
        // Criando os observadores
        Customer customer = new Customer("João Silva");
        Restaurant restaurant = new Restaurant("Pizzaria do Bairro");
        DeliveryDriver driver = new DeliveryDriver("Carlos");
        
        // Registrando os observadores
        order.addObserver(customer);
        order.addObserver(restaurant);
        order.addObserver(driver);
        
        System.out.println("=== Sistema de Delivery - Padrão Observer ===\n");
        
        // Simulando o fluxo do pedido
        order.updateStatus("Pedido em preparo");
        System.out.println();
        
        order.updateStatus("Pedido pronto para retirada");
        System.out.println();
        
        order.updateStatus("Pedido saiu para entrega");
        System.out.println();
        
        order.updateStatus("Pedido entregue");
    }
}