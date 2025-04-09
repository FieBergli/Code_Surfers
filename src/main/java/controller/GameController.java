package controller;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import model.GameState;
import model.Player;
import view.GameScreen;

public class GameController {

    private final Player player;

    public GameController(Player player) {
        this.player = player;
    }

    public void update(float deltaTime) {
        handleInput();
        player.update(deltaTime);
    }

    /**
     * Handles the input from the player
     */
    public void handleInput(){
        int deltaX = 0;

        if (Gdx.input.isKeyPressed(Input.Keys.LEFT)) deltaX = -1;
        if (Gdx.input.isKeyPressed(Input.Keys.RIGHT)) deltaX = 1;
        player.move(deltaX);

        if (Gdx.input.isKeyPressed(Input.Keys.UP) || Gdx.input.isKeyPressed(Input.Keys.SPACE)) {
            player.jump();
        }

    }
}
