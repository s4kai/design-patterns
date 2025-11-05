package structural.bridge;

public interface PaymentProvider {
    boolean processPayment(double amount, String details);
    String getTransactionId();
}