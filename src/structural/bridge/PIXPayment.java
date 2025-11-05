package structural.bridge;

public class PIXPayment extends Payment {
    private String pixKey;
    
    public PIXPayment(String pixKey, PaymentProvider provider) {
        super(provider);
        this.pixKey = pixKey;
    }
    
    public boolean pay(double amount) {
        String details = "PIX: " + pixKey;
        return provider.processPayment(amount, details);
    }
}