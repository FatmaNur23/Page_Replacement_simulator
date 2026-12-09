public class Fifo extends Algorithm {
    private final int[] loadedAt;

    public Fifo(int frames, boolean recordTrace) {
        super(frames, recordTrace);
        loadedAt = new int[frames];
    }

    @Override
    public String name() { return "FIFO"; }

    @Override
    protected void onLoad(int f) {
        loadedAt[f] = time;
    }

    @Override
    protected int chooseVictim() {
        int victim = 0;
        for (int i = 1; i < n; i++) {
            if (loadedAt[i] < loadedAt[victim]) victim = i;
        }
        return victim;
    }


}

