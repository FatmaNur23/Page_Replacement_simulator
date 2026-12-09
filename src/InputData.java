import java.util.List;

public class InputData {
    public final int frames;
    public final int tickInterval;
    public final List<Reference> refs;

    public InputData(int frames, int tickInterval, List<Reference> refs) {
        this.frames = frames;
        this.tickInterval = tickInterval;
        this.refs = refs;
    }


}
