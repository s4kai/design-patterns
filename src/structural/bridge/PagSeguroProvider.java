package structural.bridge;

public class PagSeguroProvider implements PaymentProvider {
    private String transactionId;
    
    public boolean processPayment(double amount, String details) {
        this.transactionId = "PS" + System.currentTimeMillis();
        System.out.println("PagSeguro: Processando R$" + amount + " - " + details);
        return true;
    }
    
    public String getTransactionId() {
        return transactionId;
    }
}