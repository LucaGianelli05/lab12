package it.unibo.es1;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementation of the Logics interface.
 */
public class LogicsImpl implements Logics {
    private final int size;
    private final List<Integer> buttonValues = new ArrayList<>();

    /**
     * Constructor.
     *
     * @param size the size of the logics
     */
    public LogicsImpl(final int size) {
        this.size = size;
        for (int i = 0; i < size; i++) {
            buttonValues.add(0);
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int size() {
        return size;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Integer> values() {
        return new ArrayList<>(buttonValues);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public List<Boolean> enabledStates() {
        final List<Boolean> list = new ArrayList<>();
        buttonValues.forEach(value -> {
            if (value == size) {
                list.add(false);
            } else {
                list.add(true);
            }
        });
        return list;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int hit(final int elem) {
        buttonValues.set(elem, buttonValues.get(elem) + 1);
        return buttonValues.get(elem);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String result() {
        return buttonValues.stream()
                .map(String::valueOf)
                .collect(Collectors.joining("|", "<<", ">>"));
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean toQuit() {
        final int firstVal = buttonValues.getFirst();
        return buttonValues.stream().allMatch(val -> val == firstVal);
    }
}
