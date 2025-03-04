package inf112.skeleton.view;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import inf112.skeleton.model.Ground;
import inf112.skeleton.model.Player;
import org.lwjgl.opengl.GL20;
import inf112.skeleton.app.MyGame;

public class GameScreen implements Screen {
    private OrthographicCamera camera; // bruker for å lage 2D 'kamera' kontrollerer hva som vises på skjerm
    // private GameController controller;
    // private Ground ground;
    // private Texture backround;
    private static float screenWidth = 800;
    private static float screenHeight = 600;
    public static Texture playerTexture = new Texture(Gdx.files.internal("obligator.png"));
    private Texture backround = new Texture(Gdx.files.internal("ground.png"));
    private Texture sky = new Texture(Gdx.files.internal("sky.png"));

    private MyGame game;
    private Viewport gamePort;
    private Ground ground;
    public final int WORLD_WIDTH = 8000; // full game world width
    public final int WORLD_HEIGHT = 800; // keep same height as camera
    private final int GROUND_HEIGHT = 50;

    public GameScreen(MyGame game) {
        this.game = game;
        camera = new OrthographicCamera();
        camera.setToOrtho(false, screenWidth, screenHeight);
        camera.position.set(400, WORLD_HEIGHT / 2, 0); // start cam on left side
        gamePort = new FitViewport(1000, 800, camera);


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
        Gdx.gl.glClearColor(173.0f / 255.0f, 216.0f / 255.0f, 231.0f / 255.0f, 1.0f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
        gamePort.apply();
        game.batch.setProjectionMatrix(camera.combined);
        game.batch.begin();
        //player.update(ground);

        drawRollingBackround();
        game.batch.draw(playerTexture, 0, 0);
        game.batch.end();

        game.batch.setProjectionMatrix(camera.combined);

        // shapeRenderer.rect(player.getX(), player.getY(), 50, 50);
        // Tegn spilleren
        // player.render(game.batch);
        // shapeRenderer.rect(player.getX(), player.getY(), 50, 50);
        // Tegn bakken
        // ground.render(game.batch);

    }
    private void drawRollingBackround(){
        float backroundRatio = backround.getWidth() / (float) backround.getHeight();
        float backroundHeight = gamePort.getWorldHeight() / 2;
        float backroundWidth = backroundHeight * backroundRatio;

        for (int i = 0; i < WORLD_WIDTH; i += backround.getWidth()) {
            game.batch.draw(sky, i, WORLD_HEIGHT - sky.getHeight(), sky.getWidth(), sky.getHeight());
            game.batch.draw(backround, (gamePort.getWorldWidth() - backroundWidth) / 2, 0, backroundWidth,
                    backroundHeight);
        }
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
        // batch.dispose();
        // player.dispose();
    }

    public static float getScreenHeight() {
        return screenHeight;
    }

    public static float getScreenWidth() {
        return screenWidth;
    }
}
