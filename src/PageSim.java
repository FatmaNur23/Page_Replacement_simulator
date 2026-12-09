public class PageSim {

    private static final String USAGE =
            "Usage: java PageSim input.txt\n" +
                    "       java PageSim input.txt --sweep MIN MAX";

    public static void main(String[] args) {
        try {
            run(args);
        } catch (InputParser.InputException e) {
            System.err.println("Error: " + e.getMessage());
            System.exit(1);
        }
    }

    private static void run(String[] args) throws InputParser.InputException {
        if (args.length == 0) {
            throw new InputParser.InputException("Missing input file. Usage: java PageSim input.txt [--sweep MIN MAX]");
        }

        String path = args[0];
        InputData data = InputParser.parse(path);

        if (args.length == 1) {
            printTraces(data);
        } else if (args.length == 4 && args[1].equals("--sweep")) {
            int min = parseSweepValue(args[2], "MIN");
            int max = parseSweepValue(args[3], "MAX");
            if (min < 1 || max > 20) {
                throw new InputParser.InputException("MIN and MAX must be between 1 and 20");
            }
            if (min > max) {
                throw new InputParser.InputException("MIN must not be greater than MAX");
            }
            printSweep(data, min, max);
        } else if (args.length >= 2 && args[1].startsWith("--")) {
            if (args[1].equals("--sweep")) {
                throw new InputParser.InputException("--sweep requires MIN and MAX, e.g. --sweep 1 20");
            }
            throw new InputParser.InputException("Unknown option: " + args[1]);
        } else {
            throw new InputParser.InputException("Invalid command line. Usage: java PageSim input.txt [--sweep MIN MAX]");
        }
    }

    private static int parseSweepValue(String token, String which) throws InputParser.InputException {
        try {
            return Integer.parseInt(token);
        } catch (NumberFormatException e) {
            throw new InputParser.InputException(which + " must be an integer, got \"" + token + "\"");
        }
    }

    private static void printTraces(InputData data) {
        Algorithm[] algs = {
                new Fifo(data.frames, true),
                new Lru(data.frames, true),
                new Opt(data.frames, true),
                new Clock(data.frames, true),
                new Aging(data.frames, data.tickInterval, true)
        };

        StringBuilder out = new StringBuilder();
        for (int i = 0; i < algs.length; i++) {
            if (i > 0) out.append('\n');
            algs[i].run(data.refs);
            TracePrinter.print(algs[i], out);
        }
        System.out.print(out);
    }

    private static void printSweep(InputData data, int min, int max) {
        int[][][] result = new int[5][max - min + 1][2];

        for (int f = min; f <= max; f++) {
            int k = f - min;
            Algorithm[] algs = {
                    new Fifo(f, false),
                    new Lru(f, false),
                    new Opt(f, false),
                    new Clock(f, false),
                    new Aging(f, data.tickInterval, false)
            };
            for (int a = 0; a < 5; a++) {
                algs[a].run(data.refs);
                result[a][k][0] = algs[a].getFaults();
                result[a][k][1] = algs[a].getWriteBacks();
            }
        }

        StringBuilder out = new StringBuilder();
        SweepPrinter.print(min, max, result, out);
        System.out.print(out);
    }


}


