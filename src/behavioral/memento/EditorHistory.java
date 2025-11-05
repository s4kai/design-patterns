package behavioral.memento;

import java.util.Stack;

// Caretaker - gerencia o histórico de estados
public class EditorHistory {
    private final Stack<TextMemento> history = new Stack<>();
    
    public void save(TextEditor editor) {
        history.push(editor.save());
    }
    
    public void undo(TextEditor editor) {
        if (!history.isEmpty()) {
            editor.restore(history.pop());
        }
    }
    
    public boolean canUndo() {
        return !history.isEmpty();
    }
}