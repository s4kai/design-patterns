package structural.bridge;

public abstract class Payment {
    protected PaymentProvider provider;
    
    protected Payment(PaymentProvider provider) {
        this.provider = provider;
    }
    
    public abstract boolean pay(double amount);
    
    public String getTransactionId() {
        return provider.getTransactionId();
    }
}