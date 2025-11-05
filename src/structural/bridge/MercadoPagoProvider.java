package structural.bridge;

public class MercadoPagoProvider implements PaymentProvider {
    private String transactionId;
    
    public boolean processPayment(double amount, String details) {
        this.transactionId = "MP" + System.currentTimeMillis();
        System.out.println("Mercado Pago: Processando R$" + amount + " - " + details);
        return true;
    }
    
    public String getTransactionId() {
        return transactionId;
    }
}