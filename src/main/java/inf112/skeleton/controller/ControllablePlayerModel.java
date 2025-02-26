package inf112.skeleton.controller;
import inf112.skeleton.model.GameState;

public interface ControllablePlayerModel {

    /**
     * use to move the player in y-direction
     *
     */
    void jump();

    /**
     * use to move the player in x-direction
     */
    void move();



    /**
     * uses to get the gamestate of the game
     *
     * @return the gamestate
     */
    GameState getGameState();

    /**
     * switches the gamestate
     *
     * @return a new gamestate
     */
    GameState setGameState(GameState newState);

}
