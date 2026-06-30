package app;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.ArrayBlockingQueue;

public class Logger {

    private static volatile Logger instance;
    private static final int MAX_LOGS = 1000;
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private final ArrayBlockingQueue<String> logs = new ArrayBlockingQueue<>(MAX_LOGS);

    private Logger() {
    }

    public static Logger getInstance() {
        if (instance == null) {
            synchronized (Logger.class) {
                if (instance == null) {
                    instance = new Logger();
                }
            }
        }
        return instance;
    }

    public void addLog(String message) {
        String infoLog = String.format("%s - %s", FORMATTER.format(LocalDateTime.now()), message);
        if (!logs.offer(infoLog)) {
            logs.poll();
            logs.offer(infoLog);
        }
        System.out.println(infoLog);
    }

    public void showLogs() {
        System.out.println("---All Log Entries---");
        for (String log : logs) {
            System.out.println(log);
        }
    }
}
