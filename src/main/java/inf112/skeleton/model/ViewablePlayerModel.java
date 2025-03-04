package inf112.skeleton.model;

import com.badlogic.gdx.math.Rectangle;

public interface ViewablePlayerModel {
    /**
     * Gets the player´s position
     *
     * @return the position of the player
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
