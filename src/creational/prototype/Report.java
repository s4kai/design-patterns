package creational.prototype;

public class Report extends Document {
    public Report(String title, String content) {
        this.title = title;
        this.content = content;
    }

    @Override
    public void show() {
        System.out.println("Report: " + title);
        System.out.println(content);
    }
}
