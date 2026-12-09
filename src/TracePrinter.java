import java.util.List;

public class TracePrinter {

    public static void print(Algorithm a, StringBuilder out) {
        int n = a.getFrames();

        out.append(a.title()).append('\n');


        out.append(String.format("%4s |", "Ref"));
        for (int i = 0; i < n; i++) {
            out.append(String.format("%3s ", "F" + i));
        }
        out.append(" | Fault").append('\n');


        List<Step> trace = a.getTrace();
        for (Step s : trace) {
            out.append(String.format("%4s |", s.ref));
            for (int i = 0; i < n; i++) {
                String p = (s.pages[i] == -1) ? "-" : String.valueOf(s.pages[i]);
                out.append(String.format("%3s", p));
                out.append(s.mods[i] ? '*' : ' ');
            }
            out.append(" | ").append(s.result).append('\n');
        }

        out.append("Page faults: ").append(a.getFaults())
                .append(", write-backs: ").append(a.getWriteBacks()).append('\n');
    }


}

