package inf112.skeleton.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;

import inf112.skeleton.controller.GameController;
import inf112.skeleton.model.Ground;
import inf112.skeleton.model.Player;
import org.lwjgl.opengl.GL20;
import inf112.skeleton.app.MyGame;

public class GameScreen implements Screen {
    private OrthographicCamera camera; // bruker for å lage 2D 'kamera' kontrollerer hva som vises på skjerm
    // private Player player;
    // private GameController controller;
    // private Ground ground;
    // private Texture backround;
    private float screenWidth = 800;
    private float screenHeight = 600;
    Texture texture;
    private BitmapFont font = new BitmapFont();

    private MyGame game;

    public GameScreen(MyGame game) {
        this.game = game;
        texture = new Texture(Gdx.files.internal("src/main/assets/ground.png"));

        camera = new OrthographicCamera();
        camera.setToOrtho(false, screenWidth, screenHeight);

        /*
         * backround = new Texture(Gdx.files.internal("ground.png"));
         * player = new Player(100, 100);
         * ground = new Ground(0, 0, screenWidth, 50); // Bakken starter på y=50
         * controller = new GameController(player, ground);
         * 
         */
    }

    @Override
    public void show() {

    }

    @Override
    public void render(float deltaTime) {

        // controller.handleInput(deltaTime);

        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        game.batch.begin();
        font.draw(game.batch, "Fie er søt", 200, 200);
        game.batch.draw(texture, 0, 0);

        game.batch.end();
        game.batch.setProjectionMatrix(camera.combined);

        // shapeRenderer.rect(player.getX(), player.getY(), 50, 50);
        // Tegn spilleren
        // player.render(game.batch);
        // shapeRenderer.rect(player.getX(), player.getY(), 50, 50);
        // Tegn bakken
        // ground.render(game.batch);

    }

    @Override
    public void resize(int width, int height) {

    }

    @Override
    public void pause() {
    }

    @Override
    public void resume() {
    }

    @Override
    public void hide() {
    }

    @Override
    public void dispose() {
        // batch.dispose();
        // backround.dispose();
        // player.dispose();
    }
}
