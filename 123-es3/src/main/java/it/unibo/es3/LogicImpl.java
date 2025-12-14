package it.unibo.es3;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Implementation of Logics.
 */
public final class LogicImpl implements Logics {

    private final Map<Pair<Integer, Integer>, Value> board = new HashMap<>();
    private final int size;
    private int asteriskCount;
    private final Random r = new Random();

    /**
     * Constructor of logic.
     * 
     * @param width the dimension of the board
     * 
     */
    public LogicImpl(final int width) {
        size = width;
        for (int i = 0; i < width; i++) {
            for (int j = 0; j < width; j++) {
                board.put(new Pair<>(i, j), Value.EMPTY);
            }
        }
        var position = new Pair<>(r.nextInt(width), r.nextInt(width));
        final int randomCells = 3;
        for (int i = 0; i < randomCells; i++) {
            while (board.get(position) == Value.ASTERISK) {
                position = new Pair<>(r.nextInt(width), r.nextInt(width));
            }
            asteriskCount++;
            board.replace(position, Value.ASTERISK);
        }
    }

    @Override
    public Map<Pair<Integer, Integer>, String> getCellsValue() {
        return board.entrySet()
                .stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        entry -> entry.getValue().value));
    }

    @Override
    public void goAhead() {
        final Set<Pair<Integer, Integer>> asteriskPosition = new HashSet<>();
        board.entrySet()
                .stream()
                .filter(entry -> entry.getValue() == Value.ASTERISK)
                .forEach(el -> asteriskPosition.add(el.getKey()));
        for (final Pair<Integer, Integer> position : asteriskPosition) {
            changeByPosition(position);
        }
    }

    @Override
    public boolean isFinished() {
        return asteriskCount == (long) size * size;
    }

    private void changeByPosition(final Pair<Integer, Integer> position) {
        for (int x = position.x() - 1; x <= position.x() + 1; x++) {
            for (int y = position.y() - 1; y <= position.y() + 1; y++) {
                updateCell(new Pair<>(x, y));
            }
        }
    }

    private void updateCell(final Pair<Integer, Integer> cell) {
        if (board.containsKey(cell) && board.get(cell) == Value.EMPTY) {
            board.replace(cell, Value.ASTERISK);
            asteriskCount++;
        }
    }

    private enum Value {
        EMPTY(""),
        ASTERISK("*");

        private final String value;

        Value(final String s) {
            value = s;
        }
    }
}
