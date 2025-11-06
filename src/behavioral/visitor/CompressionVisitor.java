package behavioral.visitor;

// Visitor concreto para compressão de documentos
public class CompressionVisitor implements DocumentVisitor {
    
    @Override
    public void visitPDF(PDFDocument pdf) {
        System.out.println("Comprimindo PDF: " + pdf.getFileName());
        System.out.println("Aplicando compressão de imagens e otimização de " + pdf.getPages() + " páginas");
        System.out.println("PDF comprimido com sucesso!\n");
    }
    
    @Override
    public void visitWord(WordDocument word) {
        System.out.println("Comprimindo Word: " + word.getFileName());
        System.out.println("Removendo metadados e comprimindo " + word.getWordCount() + " palavras");
        System.out.println("Word comprimido com sucesso!\n");
    }
    
    @Override
    public void visitExcel(ExcelDocument excel) {
        System.out.println("Comprimindo Excel: " + excel.getFileName());
        System.out.println("Otimizando " + excel.getSheets() + " planilhas e removendo células vazias");
        System.out.println("Excel comprimido com sucesso!\n");
    }
}