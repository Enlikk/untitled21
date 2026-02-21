package singleton;

import java.nio.file.Files;
import java.nio.file.Path;

public class LoggerConfig {

    public static void loadConfig(Logger logger) {
        try {
            String level = Files.readString(Path.of("config.txt")).trim();
            logger.setLogLevel(LogLevel.valueOf(level));
        } catch (Exception e) {
            logger.setLogLevel(LogLevel.INFO);
        }
    }
}