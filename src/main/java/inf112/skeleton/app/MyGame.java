package inf112.skeleton.app;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import inf112.skeleton.view.GameScreen;

public class MyGame extends Game {

    public SpriteBatch batch;


    @Override
    public void create() {
        batch = new SpriteBatch();
        setScreen(new GameScreen(this));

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

