package app;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import view.WelcomeScreen;

public class MyGame extends Game {

    public static SpriteBatch batch;

    @Override
    public void create() {
        batch = new SpriteBatch();
        setScreen(new WelcomeScreen(this));

    }
    @Override
    public void render(){
        super.render();
    }


    @Override
    public void dispose(){
        batch.dispose();

    }
}

