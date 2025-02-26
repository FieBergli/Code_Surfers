package inf112.skeleton.controller;
import inf112.skeleton.model.GameState;
import inf112.skeleton.view.GameScreen;

public interface ControllablePlayerModel {

    /**
     * Move the player in y-direction
     */
    void jump(int deltaY);

    /**
     * Moves the player
     */
    void move(int deltaX, GameScreen screen);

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
