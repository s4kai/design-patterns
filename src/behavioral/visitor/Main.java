package behavioral.visitor;

import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Criando diferentes tipos de documentos
        List<Document> documents = Arrays.asList(
            new PDFDocument("relatorio_vendas.pdf", 25),
            new WordDocument("contrato.docx", 1500),
            new ExcelDocument("planilha_custos.xlsx", 3)
        );
        
        System.out.println("=== PROCESSAMENTO DE DOCUMENTOS ===\n");
        
        // Aplicando compressão em todos os documentos
        System.out.println("--- COMPRESSÃO ---");
        CompressionVisitor compressor = new CompressionVisitor();
        for (Document doc : documents) {
            doc.accept(compressor);
        }
        
        // Aplicando verificação de segurança em todos os documentos
        System.out.println("--- VERIFICAÇÃO DE SEGURANÇA ---");
        SecurityScanVisitor scanner = new SecurityScanVisitor();
        for (Document doc : documents) {
            doc.accept(scanner);
        }
    }
}