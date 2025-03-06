package inf112.skeleton.view;

import inf112.skeleton.model.Position;

public interface ViewablePlayerModel {

    /**
     * Gets the player´s position
     *
     * @return Position object representing the player´s position
     */
    Position getPosition();

    /**
     * Checks if the player is alive
     *
     * @return True if player is alive
     */
    boolean isAlive();

    /**
     * Get the players number of lives
     *
     * @return number of lives
     */
    int getLives();


}
