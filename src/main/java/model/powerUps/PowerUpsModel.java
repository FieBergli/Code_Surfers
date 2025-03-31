package model.powerUps;

import model.HitBox;
import model.Position;

public interface PowerUpsModel {

    /**
     * Where the element is placed in the game
     *
     * @return the position of the element
     */
    Position getPosition();

    /**
     * To get the width of the element
     * used in collision detection
     *
     * @return the width of the element
     */
    float getWidth();

    /**
     * To get the height of the element
     * used in collision detection
     *
     * @return the height of the element
     */
    float getHeight();

    /**
     * If the element has movement
     *
     * @return is the element is moving
     */
    boolean move();

    /**
     * Object can not be used more after method gets called
     */
    void dispose();

    /**
     * Gets the HitBox of the coin
     * @return the HitBox of the coin
     */
    HitBox getHitBox();
}
