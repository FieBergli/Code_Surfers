package controller;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import model.Player;

public class GameController {

    private final Player player;

    public GameController(Player player) {
        this.player = player;
    }

    /**
     * Handles the input from the player
     * @param deltaTime the time since the last frame
     */
    public void handleInput(int deltaTime){
        int deltaX = 0;

        if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) deltaX = -1;
        if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) deltaX = 1;
        player.move(deltaX);

        if (Gdx.input.isKeyPressed(Input.Keys.UP)){ player.jump();}
        //if space also jump
        if (Gdx.input.isKeyPressed(Input.Keys.SPACE)){ player.jump();}
    }
}
