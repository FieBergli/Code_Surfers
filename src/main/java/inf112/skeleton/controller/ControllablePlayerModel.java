package inf112.skeleton.controller;
import inf112.skeleton.model.GameState;

public interface ControllablePlayerModel {

    /**
     * Move the player in y-direction
     */
    void jump();

    /**
     * Moves the player to the left
     */
    void moveLeft();

    /**
     * Moves the player to the right
     */
    void moveRight();

    /**
     * Get the gamestate of the game
     *
     * @return the gamestate
     */
    GameState getGameState();

    /**
     * Sets the gamestate
     *
     * @return a new gamestate
     */
    GameState setGameState(GameState newState);

}
