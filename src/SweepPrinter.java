public class SweepPrinter {

    private static final String[] NAMES = { "FIFO", "LRU", "OPT", "CLOCK", "AGING" };

    public static void print(int min, int max, int[][][] data, StringBuilder out) {
        int rows = max - min + 1;


        out.append("Page faults\n");
        appendHeader(out);
        for (int k = 0; k < rows; k++) {
            out.append(String.format("%6d |", min + k));
            for (int a = 0; a < 5; a++) {
                out.append(String.format("%5d |", data[a][k][0]));
            }
            out.append('\n');
        }

        out.append('\n');

        out.append("Write-backs\n");
        appendHeader(out);
        for (int k = 0; k < rows; k++) {
            out.append(String.format("%6d |", min + k));
            for (int a = 0; a < 5; a++) {
                out.append(String.format("%5d |", data[a][k][1]));
            }
            out.append('\n');
        }
    }

    private static void appendHeader(StringBuilder out) {
        out.append(String.format("%6s |", "Frames"));
        for (String name : NAMES) {
            out.append(String.format("%5s |", name));
        }
        out.append('\n');
    }


}


