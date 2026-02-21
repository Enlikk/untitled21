package singleton;

import java.io.FileWriter;
import java.io.IOException;

public class Logger {

    private static volatile Logger instance;
    private LogLevel currentLevel = LogLevel.INFO;
    private String filePath = "app.log";

    private Logger() {}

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

    public synchronized void setLogLevel(LogLevel level) {
        this.currentLevel = level;
    }

    public synchronized void log(String message, LogLevel level) {
        if (level.ordinal() >= currentLevel.ordinal()) {
            try (FileWriter writer = new FileWriter(filePath, true)) {
                writer.write(level + ": " + message + "\n");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}