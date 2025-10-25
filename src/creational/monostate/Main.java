package creational.monostate;

public class Main {
    public static void main(String[] args) {
        Logger logger1 = new Logger();
        Logger logger2 = new Logger();

        logger1.log("First message");
        logger2.log("Second message");

        logger2.setPrefix("[CUSTOM LOG]");
        logger1.log("Third message");
    }
}
