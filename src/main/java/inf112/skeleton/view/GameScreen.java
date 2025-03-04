package inf112.skeleton.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;

import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import inf112.skeleton.controller.GameController;
import inf112.skeleton.model.Player;
import org.lwjgl.opengl.GL20;
import inf112.skeleton.app.MyGame;

public class GameScreen implements Screen {

    private OrthographicCamera camera; // bruker for å lage 2D 'kamera' kontrollerer hva som vises på skjerm
    private Player player;
    private GameController controller;

    private static float SCREENWIDTH = 800;
    private static float SCREENHEIGHT = 600;
    private static int GROUNDHIGHT = (int) SCREENHEIGHT/100;

    private Texture backround = new Texture(Gdx.files.internal("bybanePink.png"));

    private MyGame game;
    private Viewport gamePort;

    public GameScreen(MyGame game) {
        this.game = game;
        camera = new OrthographicCamera();
        camera.setToOrtho(false, SCREENWIDTH, SCREENHEIGHT);
        gamePort = new FitViewport(1000, 800, camera);
        gamePort.apply();

        this.player = new Player(1, GROUNDHIGHT);
        this.controller = new GameController(player);
    }

    @Override
    public void show() {
    }

    @Override
    public void render(float deltaTime) {
        controller.handleInput((int)deltaTime);
        Gdx.gl.glClearColor(173.0f/255.0f, 216.0f/255.0f, 231.0f/255.0f, 1.0f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        gamePort.apply();
        game.batch.setProjectionMatrix(camera.combined);
        game.batch.begin();

        float backroundRatio = backround.getWidth() / (float) backround.getHeight();
        float backroundHeight = gamePort.getWorldHeight()/2;
        float backroundWidth = backroundHeight * backroundRatio;

        game.batch.draw(backround,(gamePort.getWorldWidth() - backroundWidth)/2, 0, backroundWidth, backroundHeight);
        player.render(game.batch);

        game.batch.end();

        game.batch.setProjectionMatrix(camera.combined);
    }

    @Override
    public void resize(int width, int height) {
        gamePort.update(width, height, true);
        camera.position.set(camera.viewportWidth / 2, camera.viewportHeight / 2, 0);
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
        backround.dispose(); // Frigjør bakgrunnsteksturen
        player.dispose();    // Frigjør ressurser i Player, hvis den har dispose()
    }

    public static float getScreenHeight() {
        return SCREENHEIGHT;
    }

    public static float getScreenWidth() {
        return SCREENWIDTH;
    }

    public static float getGroundHight() {return GROUNDHIGHT; }
}
