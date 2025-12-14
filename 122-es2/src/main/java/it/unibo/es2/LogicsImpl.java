package it.unibo.es2;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * implementation of logic interface.
 */
public final class LogicsImpl implements Logics {
    private final int size;
    private final Map<Pair<Integer, Integer>, Value> board = new HashMap<>();
    private Pair<Integer, Integer> lastPressed;

    /**
     * constructor for the implementation.
     * 
     * @param size the board size
     */
    public LogicsImpl(final int size) {
        this.size = size;
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                board.put(new Pair<>(i, j), Value.EMPTY);
            }
        }
    }

    @Override
    public String invertValue(final Pair<Integer, Integer> position) {
        board.replace(position, Value.setOppositeValue(board.get(position)));
        lastPressed = position;
        return board.get(position).value;
    }

    @Override
    public boolean isFinished() {
        if (lastPressed == null) {
            return false;
        }
        return checkColumn(lastPressed) || checkRow(lastPressed);
    }

    private boolean checkColumn(final Pair<Integer, Integer> cell) {
        for (int i = 0; i < size; i++) {
            if (board.get(new Pair<>(i, cell.y())) == Value.EMPTY) {
                return false;
            }
        }
        return true;
    }

    private boolean checkRow(final Pair<Integer, Integer> cell) {
        Objects.requireNonNull(lastPressed);
        for (int i = 0; i < size; i++) {
            if (board.get(new Pair<>(cell.x(), i)) == Value.EMPTY) {
                return false;
            }
        }
        return true;
    }

    private enum Value {
        ASTERISK("*"),
        EMPTY("");

        private final String value;

        Value(final String value) {
            this.value = value;
        }

        public static Value setOppositeValue(final Value previous) {
            return previous == EMPTY ? ASTERISK : EMPTY;
        }
    }
}
