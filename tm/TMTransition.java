package tm;

/**
 * Immutable transition for one Turing Machine state/symbol pair.
 */
public final class TMTransition {
    private final int nextState;
    private final int writeSymbol;
    private final int moveDelta;

    /**
     * Creates a transition.
     *
     * @param nextState state to enter after applying the transition
     * @param writeSymbol symbol to write under the tape head
     * @param moveDelta head movement, -1 for left or 1 for right
     */
    public TMTransition(int nextState, int writeSymbol, int moveDelta) {
        this.nextState = nextState;
        this.writeSymbol = writeSymbol;
        this.moveDelta = moveDelta;
    }

    /**
     * @return state to enter after this transition
     */
    public int getNextState() {
        return nextState;
    }

    /**
     * @return symbol written by this transition
     */
    public int getWriteSymbol() {
        return writeSymbol;
    }

    /**
     * @return -1 for a left move or 1 for a right move
     */
    public int getMoveDelta() {
        return moveDelta;
    }
}
