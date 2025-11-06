package behavioral.visitor;

// Visitor concreto para verificação de segurança
public class SecurityScanVisitor implements DocumentVisitor {
    
    @Override
    public void visitPDF(PDFDocument pdf) {
        System.out.println("Escaneando PDF: " + pdf.getFileName());
        System.out.println("Verificando " + pdf.getPages() + " páginas por malware e scripts maliciosos");
        System.out.println("PDF aprovado na verificação de segurança!\n");
    }
    
    @Override
    public void visitWord(WordDocument word) {
        System.out.println("Escaneando Word: " + word.getFileName());
        System.out.println("Analisando macros e " + word.getWordCount() + " palavras por conteúdo suspeito");
        System.out.println("Word aprovado na verificação de segurança!\n");
    }
    
    @Override
    public void visitExcel(ExcelDocument excel) {
        System.out.println("Escaneando Excel: " + excel.getFileName());
        System.out.println("Verificando fórmulas e " + excel.getSheets() + " planilhas por código malicioso");
        System.out.println("Excel aprovado na verificação de segurança!\n");
    }
}