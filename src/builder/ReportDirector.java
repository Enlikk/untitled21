package builder;

public class ReportDirector {

    public void construct(IReportBuilder builder) {
        builder.setHeader("REPORT HEADER");
        builder.addSection("Section 1", "Content 1");
        builder.addSection("Section 2", "Content 2");
        builder.setFooter("REPORT FOOTER");
    }
}