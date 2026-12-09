
public class Reference {
    public final int page;
    public final boolean write;
    public final String text;

    public Reference(int page, boolean write, String text) {
        this.page = page;
        this.write = write;
        this.text = text;
    }

    public String label() {
        return text;
    }


}


