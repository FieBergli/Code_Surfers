package inf112.skeleton.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import inf112.skeleton.controller.GameController;
import inf112.skeleton.model.OldLady;
import inf112.skeleton.model.Player;
import org.lwjgl.opengl.GL20;

public class GameScreen implements Screen {

    private ShapeRenderer shapeRenderer; //
    private OrthographicCamera camera; //bruker for å lage 2D 'kamera' kontrollerer hva som vises på skjerm
    private Player player;
    private GameController controller;

    private OldLady oldLady;

    public GameScreen(){
        shapeRenderer = new ShapeRenderer();
        camera = new OrthographicCamera();
        camera.setToOrtho(false, 800, 600);

        oldLady = new OldLady(200, 400, 100);

        player = new Player(100, 100);
        controller = new GameController(player);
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
        shapeRenderer.rect(player.getX(), player.getY(), 50, 50);


        shapeRenderer.rect(oldLady.startPosition(),oldLady.endPosition(), oldLady.getWidth(), oldLady.getHeight());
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
