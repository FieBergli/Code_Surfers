package model.obstacle;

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

}
