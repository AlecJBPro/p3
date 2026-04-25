package tm;

/**
 * One non-halting Turing Machine state with one transition per tape symbol.
 */
public final class TMState {
    private final int label;
    private final TMTransition[] transitions;

    /**
     * Creates a state.
     *
     * @param label integer state label from the input encoding
     * @param symbolCount number of tape alphabet symbols, including blank 0
     */
    public TMState(int label, int symbolCount) {
        this.label = label;
        this.transitions = new TMTransition[symbolCount];
    }

    /**
     * Stores the transition used when this state reads the given symbol.
     *
     * @param symbol tape symbol
     * @param transition transition for the symbol
     */
    public void setTransition(int symbol, TMTransition transition) {
        transitions[symbol] = transition;
    }

    /**
     * Returns the transition used when this state reads the given symbol.
     *
     * @param symbol tape symbol currently under the head
     * @return matching transition
     */
    public TMTransition transitionFor(int symbol) {
        return transitions[symbol];
    }

    /**
     * @return integer label for this state
     */
    public int getLabel() {
        return label;
    }
}
