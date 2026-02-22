package builder;
public class ReportDirector {
    public void constructReport(ReportBuilder builder,String header,String content,String footer){
        builder.setHeader(header);
        builder.setContent(content);
        builder.setFooter(footer);
    }
}