package structural.flyweight;

import java.util.ArrayList;
import java.util.List;

public class FileExplorer {
    private final List<File> files = new ArrayList<>();
    
    public void addFile(String name, int x, int y) {
        files.add(new File(name, x, y));
    }
    
    public void displayFiles() {
        System.out.println("=== Exibindo arquivos ===");
        files.forEach(File::display);
        System.out.println("\nEstatísticas:");
        System.out.println("Total de arquivos: " + files.size());
        System.out.println("Tipos de ícone carregados: " + IconFactory.getCreatedTypesCount());
    }
    
    public int getFileCount() {
        return files.size();
    }
}