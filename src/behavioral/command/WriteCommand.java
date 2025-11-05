package behavioral.command;

class WriteCommand implements Command {
    private final Document document;
    private final String text;
    
    public WriteCommand(Document document, String text) {
        this.document = document;
        this.text = text;
    }
    
    public void execute() {
        document.write(text);
    }
    
    public void undo() {
        document.delete(text.length());
    }
}