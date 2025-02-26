package inf112.skeleton.model;

import com.badlogic.gdx.math.Rectangle;

public interface ViewablePlayerModel {
    /**
     * Gets the player´s x-position
     *
     * @return the x-position of the playerBox
     */
    int getX();

    /**
     * Gets the player´s y-position
     *
     * @return the y-position of the playerBox
     */
    int getY();

    /**
     * @return the box surrounding the player
     */
    Rectangle playerBox();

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

    /**
     * Checks if the player is on solid ground
     *
     * @return boolean
     */
    boolean isOnPlatformGround();

    /**
     *
     * @return
     */
    Object getSprite();

}
