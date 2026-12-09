import java.util.ArrayList;
import java.util.List;

public abstract class Algorithm {
    protected final int n;
    protected final int[] page;
    protected final boolean[] mod;
    protected List<Reference> refs;
    protected int time;

    private int faults;
    private int writeBacks;
    private final boolean recordTrace;
    private final List<Step> trace = new ArrayList<Step>();

    protected Algorithm(int frames, boolean recordTrace) {
        this.n = frames;
        this.recordTrace = recordTrace;
        this.page = new int[frames];
        this.mod = new boolean[frames];
        for (int i = 0; i < frames; i++) page[i] = -1;
    }


    public abstract String name();


    public String title() {
        return name() + ", " + n + " frames";
    }


    protected abstract int chooseVictim();


    protected void onHit(int f) { }


    protected void onLoad(int f) { }


    protected void afterReference() { }

    public final void run(List<Reference> refs) {
        this.refs = refs;
        for (time = 0; time < refs.size(); time++) {
            Reference r = refs.get(time);
            String result;

            int f = findFrame(r.page);
            if (f >= 0) {
                if (r.write) mod[f] = true;
                onHit(f);
                result = "-";
            } else {
                faults++;
                boolean writeBack = false;
                f = firstEmptyFrame();
                if (f < 0) {
                    f = chooseVictim();
                    if (mod[f]) {
                        writeBack = true;
                        writeBacks++;
                    }
                }
                page[f] = r.page;
                mod[f] = r.write;
                onLoad(f);
                result = writeBack ? "FW" : "F";
            }

            afterReference();

            if (recordTrace) {
                trace.add(new Step(r.label(), page.clone(), mod.clone(), result));
            }
        }
    }

    private int findFrame(int p) {
        for (int i = 0; i < n; i++) {
            if (page[i] == p) return i;
        }
        return -1;
    }

    private int firstEmptyFrame() {
        for (int i = 0; i < n; i++) {
            if (page[i] == -1) return i;
        }
        return -1;
    }

    public int getFaults() { return faults; }
    public int getWriteBacks() { return writeBacks; }
    public int getFrames() { return n; }
    public List<Step> getTrace() { return trace; }
}

