package structural.flyweight;

public class IconType {
    private final String iconImage;
    private final String name;
    
    public IconType(String iconImage, String name) {
        this.iconImage = iconImage;
        this.name = name;
        System.out.println("Carregando ícone: " + name);
    }
    
    public void render(int x, int y, String fileName) {
        System.out.println("Renderizando " + name + " '" + fileName + "' em (" + x + "," + y + ")");
    }
}