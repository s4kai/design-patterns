package behavioral.command;

public class Main {
    public static void main(String[] args) {
        Document doc = new Document();
        Editor editor = new Editor();
        
        // User types
        editor.executeCommand(new WriteCommand(doc, "Hello "));
        editor.executeCommand(new WriteCommand(doc, "World!"));
        
        System.out.println(doc.getContent()); // "Hello World!"
        
        // User presses Ctrl+Z
        editor.undo();
        System.out.println(doc.getContent()); // "Hello "

        // User presses Ctrl+Z
        editor.undo();
        System.out.println(doc.getContent()); // ""
    }
}