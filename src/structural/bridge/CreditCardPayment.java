package structural.bridge;

public class CreditCardPayment extends Payment {
    private final String cardNumber;
    
    public CreditCardPayment(String cardNumber, PaymentProvider provider) {
        super(provider);
        this.cardNumber = cardNumber;
    }
    
    public boolean pay(double amount) {
        String details = "Cartão **** " + cardNumber.substring(cardNumber.length() - 4);
        return provider.processPayment(amount, details);
    }
}