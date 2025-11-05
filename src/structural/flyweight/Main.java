package structural.flyweight;

public class Main {
    public static void main(String[] args) {
        FileExplorer explorer = getFileExplorer();
        explorer.displayFiles();
        
        System.out.println("\n=== BENEFÍCIO DO FLYWEIGHT ===");
        System.out.println("Arquivos criados: " + explorer.getFileCount());
        System.out.println("Tipos de ícone: " + IconFactory.getCreatedTypesCount());
        System.out.println("Economia: " + (explorer.getFileCount() - IconFactory.getCreatedTypesCount()) + " objetos");
    }

    private static FileExplorer getFileExplorer() {
        FileExplorer explorer = new FileExplorer();

        // Adicionando múltiplos arquivos do mesmo tipo
        explorer.addFile("doc1.pdf", 10, 10);
        explorer.addFile("doc2.pdf", 60, 10);
        explorer.addFile("doc3.pdf", 110, 10);

        explorer.addFile("foto1.jpg", 10, 60);
        explorer.addFile("foto2.jpg", 60, 60);

        explorer.addFile("readme.txt", 10, 110);
        explorer.addFile("config.txt", 60, 110);

        explorer.addFile("relatorio.doc", 110, 110);
        return explorer;
    }
}