package behavioral.memento;

public class Main {
    public static void main(String[] args) {
        TextEditor editor = new TextEditor();
        EditorHistory history = new EditorHistory();
        
        // Simulando uso de um editor de texto
        System.out.println("=== Editor de Texto com Undo ===\n");
        
        // Escreve "Olá"
        editor.write("Olá");
        history.save(editor);
        System.out.println("Escreveu 'Olá': " + editor.getContent());
        
        // Escreve "mundo"
        editor.write(" mundo");
        history.save(editor);
        System.out.println("Escreveu ' mundo': " + editor.getContent());
        
        // Escreve "!"
        editor.write("!");
        history.save(editor);
        System.out.println("Escreveu '!': " + editor.getContent());
        
        // Desfaz última operação
        System.out.println("\n--- Desfazendo operações ---");
        history.undo(editor);
        System.out.println("Undo 1: " + editor.getContent());
        
        history.undo(editor);
        System.out.println("Undo 2: " + editor.getContent());
        
        history.undo(editor);
        System.out.println("Undo 3: " + editor.getContent());
        
        // Tenta desfazer quando não há mais histórico
        if (!history.canUndo()) {
            System.out.println("Não há mais operações para desfazer");
        }
    }
}