package tm;

/**
 * Deterministic Turing Machine with a single accepting halt state.
 */
public final class TM {
    private final TMState[] states;
    private final int haltState;

    /**
     * Creates a Turing Machine.
     *
     * @param states non-halting states
     * @param haltState label of the accepting halt state
     */
    public TM(TMState[] states, int haltState) {
        this.states = states;
        this.haltState = haltState;
    }

    /**
     * Runs this machine on the given input.
     *
     * @param input input string
     * @return final contents of every visited tape square
     */
    public String run(String input) {
        Tape tape = new Tape(input);
        int currentState = 0;
        int head = 0;

        while (currentState != haltState) {
            int symbol = tape.read(head);
            TMTransition transition = states[currentState].transitionFor(symbol);
            tape.write(head, transition.getWriteSymbol());
            head += transition.getMoveDelta();
            tape.markVisited(head);
            currentState = transition.getNextState();
        }

        return tape.visitedContents();
    }
}
