public class Lru extends Algorithm {
    private final int[] lastUsed;

    public Lru(int frames, boolean recordTrace) {
        super(frames, recordTrace);
        lastUsed = new int[frames];
    }

    @Override
    public String name() { return "LRU"; }

    @Override
    protected void onLoad(int f) {
        lastUsed[f] = time;
    }

    @Override
    protected void onHit(int f) {
        lastUsed[f] = time;
    }

    @Override
    protected int chooseVictim() {
        int victim = 0;
        for (int i = 1; i < n; i++) {
            if (lastUsed[i] < lastUsed[victim]) victim = i;
        }
        return victim;
    }


}

