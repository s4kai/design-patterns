package behavioral.visitor;

public class WordDocument implements Document {
    private String fileName;
    private int wordCount;
    
    public WordDocument(String fileName, int wordCount) {
        this.fileName = fileName;
        this.wordCount = wordCount;
    }
    
    @Override
    public void accept(DocumentVisitor visitor) {
        visitor.visitWord(this);
    }
    
    public String getFileName() { return fileName; }
    public int getWordCount() { return wordCount; }
}