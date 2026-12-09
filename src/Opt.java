public class Opt extends Algorithm {

    public Opt(int frames, boolean recordTrace) {
        super(frames, recordTrace);
    }

    @Override
    public String name() { return "OPT"; }

    @Override
    protected int chooseVictim() {
        int victim = 0;
        int furthest = -1;
        for (int i = 0; i < n; i++) {
            int next = nextUse(page[i]);
            if (next > furthest) {
                furthest = next;
                victim = i;
            }
        }
        return victim;
    }

    private int nextUse(int p) {
        for (int k = time + 1; k < refs.size(); k++) {
            if (refs.get(k).page == p) return k;
        }
        return Integer.MAX_VALUE;
    }

}


