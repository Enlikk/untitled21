package builder;

public class TextReportBuilder implements IReportBuilder {

    private Report report = new Report();

    public void setHeader(String header) {
        report.header = header;
    }

    public void addSection(String title, String content) {
        report.sections.add(title + ": " + content);
    }

    public void setFooter(String footer) {
        report.footer = footer;
    }

    public Report getReport() {
        return report;
    }
}