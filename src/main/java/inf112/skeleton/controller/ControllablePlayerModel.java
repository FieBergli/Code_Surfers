package inf112.skeleton.controller;
import inf112.skeleton.model.GameState;
import inf112.skeleton.model.Position;

public interface ControllablePlayerModel {

    /**
     * Makes the player jump
     */
    void jump();

    /**
     * Moves the player in the x direction
     * @param deltaX the distance to move the player either left or right
     */
    void move(int deltaX);

    /**
     * Get the gamestate of the game
     * 
     * @return the gamestate
     */

    GameState getGameState();

    /**
     * Sets the gameState
     *
     * @return the new gameState
     */
    GameState setGameState(GameState newState);

    /**
     * Checks if the player is on solid ground and therefor can jump
     *
     * @return true if the player is on solid ground
     */
    boolean isOnPlatformGround();

    /**
     * Checks if the move is legal
     * in other words the player can move to the position if 
     * there is no obstacle in the way or the position is not out of bounds
     * @param position the position to check
     *
     * @return true if the move is legal
     */
    boolean isLegalMove(Position position);



}
