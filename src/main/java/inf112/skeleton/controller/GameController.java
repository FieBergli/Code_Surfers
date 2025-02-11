package inf112.skeleton.controller;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import inf112.skeleton.model.Player;

public class GameController {

    private final Player player;


    public GameController(Player player) {
        this.player = player;
    }

    public void handleInput(float deltaTime){
        float deltaX = 0, deltaY = 0;

        if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) deltaX = -1;
        if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) deltaX = 1;
        if (Gdx.input.isKeyPressed(Input.Keys.UP)) deltaX = 1;
        if (Gdx.input.isKeyPressed(Input.Keys.DOWN)) deltaX = -1;

        player.move(deltaX, deltaY, deltaTime);
    }
}
