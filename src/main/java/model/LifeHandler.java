package model;

public interface LifeHandler {

    /**
    Get current status on player lives
     */
    int getLives();

    /**
    Player loses life with collision
     */
    void loseLife();

    /**
     * Checks if the player is alive
     *
     * @return True if player is alive
     */
    boolean isAlive();

    /**
     * Checks if the player is invincible
     *
     * @return true if player is invincible
     */
    boolean isInvincible();
}
