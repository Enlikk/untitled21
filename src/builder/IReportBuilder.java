package builder;

public interface IReportBuilder {
    void setHeader(String header);
    void addSection(String title, String content);
    void setFooter(String footer);
    Report getReport();
}