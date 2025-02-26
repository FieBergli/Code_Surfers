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
    private int SCREEN_WIDTH = 800;
    private int SCREEN_HEIGHT = 600;
    private Texture player = new Texture(Gdx.files.internal("obligator.png"));
    private Texture backround = new Texture(Gdx.files.internal("ground.png"));

    private BitmapFont font = new BitmapFont();

    private MyGame game;

    public GameScreen(MyGame game) {
        this.game = game;

        camera = new OrthographicCamera();
        camera.setToOrtho(false, SCREEN_WIDTH, SCREEN_HEIGHT);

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
        font.setColor(0, 0, 1, 0);
        game.batch.draw(backround, 0, 0);
        game.batch.draw(player, 0, 0);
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

    public int getScreenHeight() {
        return this.SCREEN_HEIGHT;
    }

    public int getScreenWidth() {
        return this.SCREEN_WIDTH;
    }
}
