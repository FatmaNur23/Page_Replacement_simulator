public class Step {
    public final String ref;
    public final int[] pages;
    public final boolean[] mods;
    public final String result;

    public Step(String ref, int[] pages, boolean[] mods, String result) {
        this.ref = ref;
        this.pages = pages;
        this.mods = mods;
        this.result = result;
    }


}
