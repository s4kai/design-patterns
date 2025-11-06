package behavioral.visitor;

public class PDFDocument implements Document {
    private final String fileName;
    private final int pages;
    
    public PDFDocument(String fileName, int pages) {
        this.fileName = fileName;
        this.pages = pages;
    }
    
    @Override
    public void accept(DocumentVisitor visitor) {
        visitor.visitPDF(this);
    }
    
    public String getFileName() { return fileName; }
    public int getPages() { return pages; }
}