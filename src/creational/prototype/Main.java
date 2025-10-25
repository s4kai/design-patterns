package creational.prototype;

public class Main {
    public static void main(String[] args) {
        // Template
        Report template = new Report("Monthly Report", "This is the monthly report template.");

        Report doc1 = (Report) template.clone();
        doc1.setTitle("January Report");
        doc1.setContent("Report content for January.");

        Report doc2 = (Report) template.clone();
        doc2.setTitle("February Report");
        doc2.setContent("Report content for February.");

        doc1.show();
        System.out.println();
        doc2.show();
    }
}
