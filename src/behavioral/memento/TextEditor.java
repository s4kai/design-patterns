package behavioral.memento;

// Originator - o editor de texto que pode salvar e restaurar seu estado
public class TextEditor {
    private String content;
    private int cursorPosition;
    
    public TextEditor() {
        this.content = "";
        this.cursorPosition = 0;
    }
    
    public void write(String text) {
        content += text;
        cursorPosition = content.length();
    }
    
    public void delete(int characters) {
        if (characters > content.length()) {
            content = "";
            cursorPosition = 0;
        } else {
            content = content.substring(0, content.length() - characters);
            cursorPosition = content.length();
        }
    }
    
    // Salva o estado atual
    public TextMemento save() {
        return new TextMemento(content, cursorPosition);
    }
    
    // Restaura um estado anterior
    public void restore(TextMemento memento) {
        this.content = memento.getContent();
        this.cursorPosition = memento.getCursorPosition();
    }
    
    public String getContent() {
        return content;
    }
    
    public int getCursorPosition() {
        return cursorPosition;
    }
}