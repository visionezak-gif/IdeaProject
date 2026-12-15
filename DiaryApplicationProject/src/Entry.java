
public class Entry {

    private  String body;
    private String title;
    private int id;


    public Entry(int id, String title, String body) {
        this.id = id;
        this.title = title;
        this.body = body;


    }


    public String setTitle(String title) {
        return this.title = title;
    }

    public String setBody(String body) {
        return this.body = body;
    }

    public String getTitle() {
        return title;
    }

    public String getBody() {
        return body;
    }
}
