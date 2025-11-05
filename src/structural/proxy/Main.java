package structural.proxy;

public class Main {
    public static void main(String[] args) {
        DocumentoService docs = new DocumentoProxy();
        System.out.println("=== Sistema de Documentos ===\n");
        
        // Primeira vez - vai baixar
        System.out.println("--- Primeira solicitação ---");
        docs.baixarPDF("contrato-123");
        
        // Segunda vez - pega do cache
        System.out.println("\n--- Segunda solicitação (mesmo documento) ---");
        docs.baixarPDF("contrato-123");
        
        // Documento diferente - vai baixar
        System.out.println("\n--- Terceira solicitação (documento diferente) ---");
        docs.baixarPDF("relatorio-456");
        
        // Cache novamente
        System.out.println("\n--- Quarta solicitação (cache novamente) ---");
        docs.baixarPDF("relatorio-456");
        
        // Primeiro documento continua no cache
        System.out.println("\n--- Quinta solicitação (primeiro documento novamente) ---");
        docs.baixarPDF("contrato-123");
    }
}