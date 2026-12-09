public class Clock extends Algorithm {
    private final boolean[] r;
    private int hand;

    public Clock(int frames, boolean recordTrace) {
        super(frames, recordTrace);
        r = new boolean[frames];
        hand = 0;
    }

    @Override
    public String name() { return "CLOCK"; }

    @Override
    protected void onHit(int f) {
        r[f] = true;
    }

    @Override
    protected void onLoad(int f) {
        r[f] = true;
    }

    @Override
    protected int chooseVictim() {
        while (r[hand]) {
            r[hand] = false;
            hand = (hand + 1) % n;
        }
        int victim = hand;
        hand = (hand + 1) % n;
        return victim;
    }

}

