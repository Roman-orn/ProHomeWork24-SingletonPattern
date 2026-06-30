package app;

public class Main {

    static void main(String[] args) {

        Logger logger1 = Logger.getInstance();
        Logger logger2 = Logger.getInstance();

        System.out.printf("logger1 == logger2: %s\n", logger1 == logger2);

        logger1.addLog("First log");
        logger2.addLog("Second log");

        Logger logger3 = Logger.getInstance();
        logger3.showLogs();
    }
}
