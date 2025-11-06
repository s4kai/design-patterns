package behavioral.state;

public class Order {
    private OrderState state;
    private final String id;
    private final String items;
    
    public Order(String id, String items) {
        this.id = id;
        this.items = items;
        this.state = new PendingState();
    }
    
    public void processNext() {
        state.processOrder(this);
    }
    
    public void cancel() {
        state.cancelOrder(this);
    }
    
    public void setState(OrderState state) {
        this.state = state;
    }
    
    public String getStatus() {
        return state.getStatus();
    }
    
    public String getId() {
        return id;
    }
    
    public String getItems() {
        return items;
    }
}