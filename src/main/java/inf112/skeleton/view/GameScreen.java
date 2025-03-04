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
    public static OrthographicCamera camera; // bruker for å lage 2D 'kamera' kontrollerer hva som vises på skjerm
    private Player player;
    private GameController controller;

    private static float SCREENWIDTH = 800;
    private static float SCREENHEIGHT = 600;
    private static int GROUNDHIGHT = (int) SCREENHEIGHT/100;

    private Texture backround = new Texture(Gdx.files.internal("bybanePink.png"));
    private Texture sky = new Texture(Gdx.files.internal("sky.png"));

    private MyGame game;
    private Viewport gamePort;
    public static final int WORLD_WIDTH = 8000; // full game world width
    public final int WORLD_HEIGHT = 800; // keep same height as camera
    private final int GROUND_HEIGHT = 50;

    public GameScreen(MyGame game) {
        this.game = game;
        camera = new OrthographicCamera();
        camera.setToOrtho(false, SCREENWIDTH, SCREENHEIGHT);
        camera.position.set(400, WORLD_HEIGHT / 2, 0); // start cam on left side
        gamePort = new FitViewport(1000, 800, camera);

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
        updateCamera();

        gamePort.apply();
        game.batch.setProjectionMatrix(camera.combined);

        game.batch.begin();
        drawRollingBackround();
        player.render(game.batch);
        game.batch.end();

    }
    private void drawRollingBackround(){
        float backroundRatio = backround.getWidth() / (float) backround.getHeight();
        float backroundHeight = gamePort.getWorldHeight() / 2;
        float backroundWidth = backroundHeight * backroundRatio;

        float cameraTravelled = camera.position.x - camera.viewportWidth/2;

        int numBackrounds = (int) Math.ceil(WORLD_WIDTH/backroundWidth);

        for (int i = 0; i < numBackrounds; i ++) {

            float currentWidth = i * backroundWidth;
            game.batch.draw(sky, currentWidth, WORLD_HEIGHT - sky.getHeight(), sky.getWidth(), sky.getHeight());
            //check if end of game
            if ((currentWidth + backroundWidth)> WORLD_WIDTH){
                float remainingWidth = WORLD_WIDTH - currentWidth;
                game.batch.draw(backround, currentWidth, 0, remainingWidth, backroundHeight);
            }
            game.batch.draw(backround, currentWidth,0, backroundWidth, backroundHeight);
        }
    }

    private void updateCamera(){
        if (player.getPosition().getX() > camera.position.x) {
            camera.position.x = player.getPosition().getX();
        }

        clampCamera();
        camera.update();
    }

    public static float getCameraX() {
        return camera.position.x;
    }

    private void clampCamera(){
        float halfViewportWidth = camera.viewportWidth / 2;

        // Define camera limits based on background size
        float minCameraX = halfViewportWidth;
        float maxCameraX = WORLD_WIDTH - halfViewportWidth;

        // Clamp the camera position within world boundaries
        camera.position.x = Math.max(minCameraX, Math.min(camera.position.x, maxCameraX));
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
