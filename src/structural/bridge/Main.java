package structural.bridge;

public class Main {
    public static void main(String[] args) {
        // Different types of implementations of Gateway + Method
        Payment[] payments = {
            new CreditCardPayment("1234567890123456", new PagSeguroProvider()),
            new PIXPayment("usuario@email.com", new MercadoPagoProvider()),
            new BoletoPayment(new PagSeguroProvider()),
            new CreditCardPayment("9876543210987654", new MercadoPagoProvider())
        };
        
        // Process payments
        for (Payment payment : payments) {
            if (payment.pay(150.00)) {
                System.out.println("✓ Pagamento aprovado: " + payment.getTransactionId());
            }
            System.out.println();
        }
    }
}