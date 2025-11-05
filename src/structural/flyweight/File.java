package structural.flyweight;

public class File {
    private final String name;
    private final int x, y;
    private final IconType iconType;
    
    public File(String name, int x, int y) {
        this.name = name;
        this.x = x;
        this.y = y;
        String extension = getFileExtension(name);
        this.iconType = IconFactory.getIconType(extension);
    }
    
    private String getFileExtension(String fileName) {
        int lastDot = fileName.lastIndexOf('.');
        return lastDot > 0 ? fileName.substring(lastDot + 1).toLowerCase() : "unknown";
    }
    
    public void display() {
        iconType.render(x, y, name);
    }
    
    public String getName() {
        return name;
    }
}