package structural.bridge;

public class BoletoPayment extends Payment {
    public BoletoPayment(PaymentProvider provider) {
        super(provider);
    }
    
    public boolean pay(double amount) {
        String details = "Boleto bancário";
        return provider.processPayment(amount, details);
    }
}