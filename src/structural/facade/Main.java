package structural.facade;

public class Main {
    public static void main(String[] args) {
        ProcessadorPagamento pagamento = new ProcessadorPagamento();
        System.out.println("🛒 Loja Online - Processamento de Pagamentos\n");
        
        // Caso 1: Pagamento válido
        System.out.println("--- Compra 1 ---");
        pagamento.processarCompra("1234567890123456", "12345678901", 299.90, "cliente@email.com");
        
        // Caso 2: Cartão inválido
        System.out.println("\n--- Compra 2 ---");
        pagamento.processarCompra("123", "12345678901", 150.00, "cliente2@email.com");
        
        // Caso 3: Valor suspeito (fraude)
        System.out.println("\n--- Compra 3 ---");
        pagamento.processarCompra("9876543210987654", "98765432100", 6000.00, "cliente3@email.com");
    }
}