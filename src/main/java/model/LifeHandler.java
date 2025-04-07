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
    checks if player has more lives, returns a booelan
     */
    boolean isAlive();

    boolean isInvincible();
}
