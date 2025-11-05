package behavioral.memento;

// Memento - armazena o estado do texto
public class TextMemento {
    private final String content;
    private final int cursorPosition;
    
    public TextMemento(String content, int cursorPosition) {
        this.content = content;
        this.cursorPosition = cursorPosition;
    }
    
    public String getContent() {
        return content;
    }
    
    public int getCursorPosition() {
        return cursorPosition;
    }
}