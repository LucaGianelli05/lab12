package it.unibo.es3;

import java.util.Map;

/**
 * logic interface for the game.
 */
public interface Logics {

    /**
     * Get current cells value.
     * 
     * @return map with the cells value
     */
    Map<Pair<Integer, Integer>, String> getCellsValue();

    /**
     * Do a step in the game.
     */
    void goAhead();

    /**
     * the game is finished.
     * 
     * @return true:yes or false:no
     */
    boolean isFinished();
}
