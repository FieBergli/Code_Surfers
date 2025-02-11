package inf112.skeleton.app;

import com.badlogic.gdx.Game;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import inf112.skeleton.view.GameScreen;

public class MyGame extends Game {

    @Override
    public void create() {
        setScreen(new GameScreen());
    }

}
