public class Aging extends Algorithm {
    private final int tickInterval;
    private final boolean[] r;
    private final int[] counter;

    public Aging(int frames, int tickInterval, boolean recordTrace) {
        super(frames, recordTrace);
        this.tickInterval = tickInterval;
        r = new boolean[frames];
        counter = new int[frames];
    }

    @Override
    public String name() { return "AGING"; }

    @Override
    public String title() {
        return name() + ", " + n + " frames, T = " + tickInterval;
    }

    @Override
    protected void onHit(int f) {
        r[f] = true;
    }

    @Override
    protected void onLoad(int f) {
        counter[f] = 0;
        r[f] = true;
    }


    @Override
    protected void afterReference() {
        if ((time + 1) % tickInterval != 0) return;
        for (int i = 0; i < n; i++) {
            if (page[i] == -1) continue;
            counter[i] = (counter[i] >> 1) | (r[i] ? 0x80 : 0);
            r[i] = false;
        }
    }

    @Override
    protected int chooseVictim() {
        int victim = 0;
        for (int i = 1; i < n; i++) {
            if (counter[i] < counter[victim]) victim = i;
        }
        return victim;
    }


}

