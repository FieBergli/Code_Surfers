package model;

/**
 * An interface for the common logic for the player and other objects visible on
 * the screen
 */
public interface ICommonLogic {


    /**
     * if the object crashes into one of the suitcases on screen
     *
     * @param hitBox the hitBox of current object
     * @return true if collides, false else
     */
    boolean collisionWithSuitcases(HitBox hitBox);

    /**
     * checks if the hitBoxes of two objects overlap
     * @param hitBox1 first object
     * @param hitBox2 second object
     * @return true if overlapping, false else
     */
    boolean collision(HitBox hitBox1, HitBox hitBox2);

    /**
     * If object crashes into on of the old ladies on screen
     *
     * @param hitBox the hitbox of current object
     * @return true if collides, false else
     */
    boolean collisionWithOldLadies(HitBox hitBox);

    /**
     * If player player crasher into a ticket inspector
     * @param hitBox
     * @return true if collides, false else
     */
    boolean collisionWithTicketInspector(HitBox hitBox);


    /**
     * Check if object is in the screen
     * @param hitBox the hitBox of current object
     * @return true, if in screen, else false
     */
    boolean isInScreen(HitBox hitBox);


    /**
     * Check if object in on ground
     * @param hitBox the objects hitBox
     * @return true, if on ground, else false
     */
    boolean isOnGround(HitBox hitBox);


    // is legal move



}
