package behavioral.visitor;

// Interface do Visitor que define operações para cada tipo de documento
public interface DocumentVisitor {
    void visitPDF(PDFDocument pdf);
    void visitWord(WordDocument word);
    void visitExcel(ExcelDocument excel);
}