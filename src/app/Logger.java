package app;

import java.util.ArrayList;
import java.util.List;

public class Logger {

    private static Logger instance;

    private List<String> logs = new ArrayList<>();

    private Logger() {
    }

    public static Logger getInstance() {
        if (instance == null) {
            instance = new Logger();
        }
        return instance;
    }

    public void addLog(String massage) {
        logs.add(massage);
    }

    public void getLogs() {
        System.out.println("---List of log---");
        for (String log : logs) {
            System.out.println(log);
        }
    }
}
