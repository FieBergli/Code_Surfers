package inf112.skeleton.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import inf112.skeleton.controller.GameController;
import inf112.skeleton.model.Ground;
import inf112.skeleton.model.Player;
import org.lwjgl.opengl.GL20;

public class GameScreen implements Screen {
    private SpriteBatch batch;

    private OrthographicCamera camera; //bruker for å lage 2D 'kamera' kontrollerer hva som vises på skjerm
    private Player player;
    private GameController controller;
    private Ground ground;

    private float screenWidth = 800;
    private float screenHeight = 600;

    public GameScreen(){
        batch = new SpriteBatch();
        camera = new OrthographicCamera();
        camera.setToOrtho(false, screenWidth, screenHeight);

        //backround = new Texture('Backround.png');
        player = new Player(100, 100);
        ground = new Ground(0, 0, screenWidth, 50); // Bakken starter på y=50
        controller = new GameController(player, ground);
    }

    @Override
    public void show() {

    }

    @Override
    public void render(float deltaTime) {
        controller.handleInput(deltaTime);

        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        shapeRenderer.setProjectionMatrix(camera.combined);
        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        //shapeRenderer.rect(player.getX(), player.getY(), 50, 50);

        // Tegn spilleren
        player.render(shapeRenderer);
        //shapeRenderer.rect(player.getX(), player.getY(), 50, 50);

        // Tegn bakken
        //shapeRenderer.setColor(0, 1, 0, 1);
        ground.render(shapeRenderer);

        shapeRenderer.end();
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
        shapeRenderer.dispose();
    }
}
