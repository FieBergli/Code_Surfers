package model.obstacle;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import java.util.List;

/**
 * Factory of items that appears on the gameScreen.
 * T is the item
 * @param <T>
 */
public interface Factory<T> {

    /**
     * Generates random placed items objects, and adds the items to the itemsList
     * @param count is the number of items added in the list
     */
    List<T> generateItemsList(int count);

//    /**
//     * Renders the items on the screen
//     * Used in the GameScreen class
//     * @param batch the spritebatch to render the items on
//     */
//    void render(SpriteBatch batch);

}
