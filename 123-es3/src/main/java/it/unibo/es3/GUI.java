package it.unibo.es3;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import java.io.Serial;
import java.util.HashMap;
import java.util.Map;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.FlowLayout;
/**
 * GUI for the game.
 */

public final class GUI extends JFrame {

    @Serial
    private static final long serialVersionUID = 1L;
    private final Map<Pair<Integer, Integer>, JButton> cells = new HashMap<>();

    /**
     * Constructor.
     *
     * @param width the size of the grid
     */
    public GUI(final int width) {
        final Logics logic = new LogicImpl(width);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        // Create a panel with a grid layout
        final JPanel canva = new JPanel(new BorderLayout());
        final JPanel gridPanel = new JPanel(new GridLayout(width, width));
        final JPanel stepPanel = new JPanel(new FlowLayout());
        this.getContentPane().add(canva);
        canva.add(gridPanel, BorderLayout.CENTER);
        canva.add(stepPanel, BorderLayout.SOUTH);
        // Create buttons and add them to the panel
        final Map<Pair<Integer, Integer>, String> values = logic.getCellsValue();
        for (int i = 0; i < width; i++) {
            for (int j = 0; j < width; j++) {
                final Pair<Integer, Integer> pos = new Pair<>(i, j);
                final JButton button = new JButton();
                button.setText(values.containsKey(pos) ? values.get(pos) : "");
                this.cells.put(pos, button);
                gridPanel.add(button);
            }
        }
        final JButton stepButton = new JButton();
        stepButton.addActionListener(e -> {
            if (logic.isFinished()) {
                dispose();
            }
            logic.goAhead();
            logic.getCellsValue().entrySet().forEach(
                    pairStringEntry -> cells.get(pairStringEntry.getKey()).setText(pairStringEntry.getValue()));
        });
        stepPanel.add(stepButton);
        pack();
        this.setVisible(true);
    }
}
