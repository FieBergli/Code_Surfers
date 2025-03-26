package model.obstacle;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import java.util.List;

public interface Factory<T> {

    /**
     * Gets the list with the obstacles
     * Used in the GameScreen class
     * @return a list with the obstacles
     */
    List<T> getObstaclesList();

    /**
     * Generates random placed obstacle objects, and adds the obstacle to the obstacleList
     * @param count is the number of obstacles added in the list
     */
    List<T> generateObstacleList(int count);

    /**
     * Renders the obstacles on the screen
     * Used in the GameScreen class
     * @param batch the spritebatch to render the obstacles on
     */
    void render(SpriteBatch batch);

}
