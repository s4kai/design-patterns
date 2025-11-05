package structural.flyweight;

import java.util.HashMap;
import java.util.Map;

public class IconFactory {
    private static final Map<String, IconType> iconTypes = new HashMap<>();
    
    public static IconType getIconType(String extension) {
        IconType iconType = iconTypes.get(extension);
        if (iconType == null) {
            iconType = switch (extension) {
                case "pdf" -> new IconType("pdf_icon.png", "PDF");
                case "jpg" -> new IconType("image_icon.png", "Imagem");
                case "txt" -> new IconType("text_icon.png", "Texto");
                case "doc" -> new IconType("doc_icon.png", "Documento");
                default -> new IconType("file_icon.png", "Arquivo");
            };
            iconTypes.put(extension, iconType);
        }
        return iconType;
    }
    
    public static int getCreatedTypesCount() {
        return iconTypes.size();
    }
}