import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class InputParser {

    public static class InputException extends Exception {
        public InputException(String message) { super(message); }
    }

    public static InputData parse(String path) throws InputException {
        List<String> rawLines;
        try {
            rawLines = Files.readAllLines(Paths.get(path), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new InputException("Cannot read file: " + path);
        } catch (InvalidPathException e) {
            throw new InputException("Invalid file path: " + path);
        }


        if (!rawLines.isEmpty() && rawLines.get(0).startsWith("\uFEFF")) {
            rawLines.set(0, rawLines.get(0).substring(1));
        }


        List<String> lines = new ArrayList<String>();
        List<Integer> lineNumbers = new ArrayList<Integer>();
        for (int i = 0; i < rawLines.size(); i++) {
            String s = rawLines.get(i).trim();
            if (!s.isEmpty()) {
                lines.add(s);
                lineNumbers.add(i + 1);
            }
        }

        if (lines.isEmpty()) {
            throw new InputException("Input file is empty");
        }
        int frames = parseInt(lines.get(0), lineNumbers.get(0), "number of frames");
        if (frames < 1 || frames > 20) {
            throw new InputException("Number of frames must be between 1 and 20, got " + frames);
        }

        if (lines.size() < 2) {
            throw new InputException("Missing tick interval T");
        }
        int tick = parseInt(lines.get(1), lineNumbers.get(1), "tick interval T");
        if (tick < 1 || tick > 1000) {
            throw new InputException("Tick interval T must be between 1 and 1000, got " + tick);
        }


        List<Reference> refs = new ArrayList<Reference>();
        for (int i = 2; i < lines.size(); i++) {
            String[] tokens = lines.get(i).split("[ \t]+");
            for (String tok : tokens) {
                if (tok.isEmpty()) continue;
                refs.add(parseReference(tok, lineNumbers.get(i)));
                if (refs.size() > 1000) {
                    throw new InputException("Reference string must contain at most 1000 references");
                }
            }
        }

        if (refs.isEmpty()) {
            throw new InputException("No reference string");
        }

        return new InputData(frames, tick, refs);
    }


    private static int parseInt(String token, int lineNumber, String what) throws InputException {
        if (!isDigits(token) || token.length() > 9) {
            throw new InputException("Line " + lineNumber + ": " + what
                    + " must be an integer, got \"" + token + "\"");
        }
        return Integer.parseInt(token);
    }

    private static Reference parseReference(String token, int lineNumber) throws InputException {
        boolean write = token.endsWith("w");
        String digits = write ? token.substring(0, token.length() - 1) : token;


        if (!isDigits(digits)) {
            throw new InputException("Line " + lineNumber + ": invalid reference \"" + token + "\"");
        }
        if (digits.length() > 3 || Integer.parseInt(digits) > 99) {
            throw new InputException("Line " + lineNumber
                    + ": page number must be between 0 and 99, got \"" + token + "\"");
        }
        return new Reference(Integer.parseInt(digits), write, token);
    }

    private static boolean isDigits(String s) {
        if (s.isEmpty()) return false;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c < '0' || c > '9') return false;
        }
        return true;
    }
}

