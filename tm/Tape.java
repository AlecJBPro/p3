package tm;

/**
 * Sparse-in-spirit bi-infinite tape backed by a growable array.
 */
public final class Tape {
    private int[] cells;
    private int offset;
    private int minVisited;
    private int maxVisited;

    /**
     * Creates a tape initialized with the input string starting at position 0.
     *
     * @param input input symbols as digits, or an empty string for all blanks
     */
    public Tape(String input) {
        int initialLength = Math.max(16, input.length() * 2 + 16);
        cells = new int[initialLength];
        offset = initialLength / 2;
        minVisited = 0;
        maxVisited = Math.max(0, input.length() - 1);

        for (int i = 0; i < input.length(); i++) {
            cells[offset + i] = input.charAt(i) - '0';
        }
    }

    /**
     * Reads the symbol at the given logical tape position.
     *
     * @param position logical tape position
     * @return symbol at the position, or 0 for blank
     */
    public int read(int position) {
        markVisited(position);
        return cells[indexFor(position)];
    }

    /**
     * Writes a symbol at the given logical tape position.
     *
     * @param position logical tape position
     * @param symbol symbol to store
     */
    public void write(int position, int symbol) {
        markVisited(position);
        cells[indexFor(position)] = symbol;
    }

    /**
     * Marks a logical position as visited.
     *
     * @param position logical tape position
     */
    public void markVisited(int position) {
        if (position < minVisited) {
            minVisited = position;
        } else if (position > maxVisited) {
            maxVisited = position;
        }
        ensureCapacity(position);
    }

    /**
     * Builds the final tape contents from the leftmost through rightmost
     * visited positions.
     *
     * @return final visited tape contents
     */
    public String visitedContents() {
        StringBuilder output = new StringBuilder(maxVisited - minVisited + 1);
        for (int position = minVisited; position <= maxVisited; position++) {
            output.append((char) ('0' + cells[indexFor(position)]));
        }
        return output.toString();
    }

    private int indexFor(int position) {
        ensureCapacity(position);
        return position + offset;
    }

    private void ensureCapacity(int position) {
        int index = position + offset;
        if (index >= 0 && index < cells.length) {
            return;
        }

        int oldLength = cells.length;
        int newLength = oldLength;
        int requiredLeft = Math.max(0, -index);
        int requiredRight = Math.max(0, index - oldLength + 1);
        while (newLength < oldLength + requiredLeft + requiredRight + 16) {
            newLength *= 2;
        }

        int newOffset = offset + requiredLeft + (newLength - oldLength - requiredLeft - requiredRight) / 2;
        int[] expanded = new int[newLength];
        System.arraycopy(cells, 0, expanded, newOffset - offset, oldLength);
        cells = expanded;
        offset = newOffset;
    }
}
