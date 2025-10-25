package creational.prototype;

public abstract class Document implements Cloneable {
    protected String title;
    protected String content;

    public void setTitle(String title) { this.title = title; }
    public void setContent(String content) { this.content = content; }

    public abstract void show();

    @Override
    public Document clone() {
        try {
            return (Document) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Cloning not supported");
        }
    }
}
