package builder;

import java.util.ArrayList;
import java.util.List;

public class Report {
    String header;
    List<String> sections = new ArrayList<>();
    String footer;

    public void export() {
        System.out.println(header);
        sections.forEach(System.out::println);
        System.out.println(footer);
    }
}