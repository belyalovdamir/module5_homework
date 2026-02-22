package builder;
public class Report {
    private String header;
    private String content;
    private String footer;
    public String getHeader(){return header;}
    public String getContent(){return content;}
    public String getFooter(){return footer;}
    public void setHeader(String header){this.header=header;}
    public void setContent(String content){this.content=content;}
    public void setFooter(String footer){this.footer=footer;}
    public String render(){
        return header+"\n"+content+"\n"+footer;
    }
}