package structural.proxy;

public class DocumentoServiceImpl implements DocumentoService {
    public byte[] baixarPDF(String id) {
        System.out.println("🌐 Baixando documento " + id + " do servidor...");
        // Simula download lento
        try { 
            Thread.sleep(2000); 
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("✅ Download concluído: " + id);
        return ("Conteúdo do PDF " + id).getBytes();
    }
}