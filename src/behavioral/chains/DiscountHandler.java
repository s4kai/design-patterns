package behavioral.chains;

public abstract class DiscountHandler {
    protected DiscountHandler next;
    
    public void setNext(DiscountHandler handler) {
        this.next = handler;
    }
    
    public abstract double applyDiscount(double price, String customerType, int quantity);
}