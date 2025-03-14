package app;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import view.GameoverScreen;
import view.WelcomeScreen;

public class MyGame extends Game {

    public SpriteBatch batch;

    @Override
    public void create() {
        batch = new SpriteBatch();
        setScreen(new GameoverScreen(this));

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

