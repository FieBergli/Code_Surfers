package inf112.skeleton.controller;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import inf112.skeleton.model.Ground;
import inf112.skeleton.model.Player;

public class GameController {

    private final Player player;
    private final Ground ground;


    public GameController(Player player, Ground ground) {
        this.player = player;
        this.ground = ground;
    }

    public void handleInput(float deltaTime){
        float deltaX = 0, deltaY = 0;

        if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) deltaX = -1;
        if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) deltaX = 1;
        if (Gdx.input.isKeyPressed(Input.Keys.UP)) deltaY = 1;
        if (Gdx.input.isKeyPressed(Input.Keys.DOWN)) deltaY = -1;

        player.move(deltaX, deltaY, ground);
    }
}
