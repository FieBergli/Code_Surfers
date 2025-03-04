package inf112.skeleton.controller;
import inf112.skeleton.model.GameState;
import inf112.skeleton.model.Position;
import inf112.skeleton.view.GameScreen;

public interface ControllablePlayerModel {

    /**
     * Move the player in y-direction
     */
    void jump();

    /**
     * Moves the player
     */
    void move(int deltaX);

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

    /**
     * Checks if the player is on solid ground
     *
     * @return boolean
     */
    boolean isOnPlatformGround();

    /**
     * Checks if the player is on solid ground
     *
     * @return boolean
     */
    boolean isLegalMove(Position position);



}
