package structural.proxy;

import java.util.HashMap;
import java.util.Map;

public class DocumentoProxy implements DocumentoService {
    private final DocumentoServiceImpl documentService = new DocumentoServiceImpl();
    private final Map<String, byte[]> cache = new HashMap<>();
    
    public byte[] baixarPDF(String id) {
        if (cache.containsKey(id)) {
            System.out.println("⚡ Documento " + id + " encontrado no cache");
            return cache.get(id);
        }
        
        // Só baixa se não estiver no cache
        byte[] documento = documentService.baixarPDF(id);
        cache.put(id, documento);
        return documento;
    }
}