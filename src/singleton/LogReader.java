package singleton;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class LogReader {

    public static void read(LogLevel level) throws Exception {
        List<String> lines = Files.readAllLines(Path.of("app.log"));
        for (String line : lines) {
            if (line.startsWith(level.toString())) {
                System.out.println(line);
            }
        }
    }
}