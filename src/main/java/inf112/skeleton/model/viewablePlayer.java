package inf112.skeleton.model;

import java.awt.*;

public interface viewablePlayer {
    /**
     * the start position for the bird
     *
     * @return the x of the birdBox
     */
    int getX();

    /**
     * the start position for the bird
     *
     * @return the y of the birdBox
     */
    int getY();

    /**
     *
     * @return the box surrounding the player
     */
    Rectangle playerBox();

}
