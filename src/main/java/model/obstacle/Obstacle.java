package model.obstacle;

import model.HitBox;
import model.Position;

public interface Obstacle {

    /**
     * Gets the obstacle´s position
     *
     * @return the position of the obstacle
     */
    Position getPosition();

    /**
     * Gets the width of the obstacle
     *
     * @return the width of the obstacle
     */
    int getWidth();

    /**
     * Gets the height of the obstacle
     *
     * @return the height of the obstacle
     */
    int getHeight();

    /**
     * Moves the obstacle
     */
    void move();

    /**
     * Gets the HitBox of the obstacle
     * @return the HitBox of the obstacle
     */
    HitBox getHitBox();
}
