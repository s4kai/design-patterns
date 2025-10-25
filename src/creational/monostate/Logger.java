package creational.monostate;

public class Logger{
    private static String logPrefix = "[LOG]";
    private static int logCount = 0;

    public void log(String message) {
        logCount++;
        System.out.println(logPrefix + " " + message + " (total logs: " + logCount + ")");
    }

    public void setPrefix(String prefix) {
        logPrefix = prefix;
    }
}