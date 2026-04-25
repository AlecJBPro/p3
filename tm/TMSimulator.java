package tm;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/**
 * Command-line entry point for the CS 361 Turing Machine simulator.
 */
public final class TMSimulator {
    private TMSimulator() {
        // Utility class.
    }

    /**
     * Parses the input file, runs the encoded Turing Machine, and prints the
     * final contents of the visited tape cells.
     *
     * @param args one argument: path to the TM encoding file
     * @throws IOException if the input file cannot be read
     */
    public static void main(String[] args) throws IOException {
        if (args.length != 1) {
            System.err.println("Usage: java tm.TMSimulator <input-file>");
            System.exit(1);
        }

        ParsedInput parsed = parse(Path.of(args[0]));
        System.out.println(parsed.machine.run(parsed.input));
    }

    private static ParsedInput parse(Path path) throws IOException {
        List<String> lines = Files.readAllLines(path);
        if (lines.size() < 2) {
            throw new IllegalArgumentException("Input file must contain at least two header lines.");
        }

        int totalStates = Integer.parseInt(lines.get(0).trim());
        int sigmaSymbols = Integer.parseInt(lines.get(1).trim());
        int tapeSymbols = sigmaSymbols + 1;
        int nonHaltingStates = totalStates - 1;
        int transitionCount = nonHaltingStates * tapeSymbols;

        if (lines.size() < 2 + transitionCount) {
            throw new IllegalArgumentException("Input file is missing transition lines.");
        }

        TMState[] states = new TMState[nonHaltingStates];
        for (int state = 0; state < nonHaltingStates; state++) {
            states[state] = new TMState(state, tapeSymbols);
        }

        int lineIndex = 2;
        for (int state = 0; state < nonHaltingStates; state++) {
            for (int symbol = 0; symbol < tapeSymbols; symbol++) {
                states[state].setTransition(symbol, parseTransition(lines.get(lineIndex++)));
            }
        }

        String input = "";
        if (lineIndex < lines.size()) {
            input = lines.get(lineIndex).trim();
        }

        return new ParsedInput(new TM(states, totalStates - 1), input);
    }

    private static TMTransition parseTransition(String line) {
        String[] parts = line.trim().split(",");
        if (parts.length != 3) {
            throw new IllegalArgumentException("Invalid transition line: " + line);
        }

        int nextState = Integer.parseInt(parts[0].trim());
        int writeSymbol = Integer.parseInt(parts[1].trim());
        String move = parts[2].trim();
        int moveDelta;
        if ("L".equals(move)) {
            moveDelta = -1;
        } else if ("R".equals(move)) {
            moveDelta = 1;
        } else {
            throw new IllegalArgumentException("Invalid move direction: " + move);
        }

        return new TMTransition(nextState, writeSymbol, moveDelta);
    }

    private static final class ParsedInput {
        private final TM machine;
        private final String input;

        private ParsedInput(TM machine, String input) {
            this.machine = machine;
            this.input = input;
        }
    }
}
