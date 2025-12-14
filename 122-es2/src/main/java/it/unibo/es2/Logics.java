package it.unibo.es2;

/**
 * logic interface for the game.
 */
public interface Logics {
    /**
     * invert the value at the specified position.
     * 
     * @param position the position
     * @return the new value
     */
    String invertValue(Pair<Integer, Integer> position);

    /**
     * check if the game is finished.
     * 
     * @return true: yes false: no
     */
    boolean isFinished();

}
