package behavioral.visitor;

public class ExcelDocument implements Document {
    private final String fileName;
    private final int sheets;
    
    public ExcelDocument(String fileName, int sheets) {
        this.fileName = fileName;
        this.sheets = sheets;
    }
    
    @Override
    public void accept(DocumentVisitor visitor) {
        visitor.visitExcel(this);
    }
    
    public String getFileName() { return fileName; }
    public int getSheets() { return sheets; }
}