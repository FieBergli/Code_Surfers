package view;

import model.Position;

public interface ViewablePlayerModel {

    /**
     * Gets the player´s position
     *
     * @return Position object representing the player´s position
     */
    Position getPosition();

    /**
     * Get the players number of lives
     *
     * @return number of lives
     */
    int getLives();


}
