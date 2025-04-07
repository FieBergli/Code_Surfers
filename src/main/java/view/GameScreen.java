package view;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import controller.GameController;
import model.Player;
import model.obstacle.*;
import model.powerUps.CoinFactory;
import org.lwjgl.opengl.GL20;
import app.MyGame;
import model.powerUps.Coin;

import java.util.List;


public class GameScreen implements Screen {
    public static OrthographicCamera camera; // used to make 2D 'camera' controls what is shown on screen
    private Player player;
    private GameController controller;

    private Texture background = new Texture(Gdx.files.internal("bybanePink.png"));
    private Texture sky = new Texture(Gdx.files.internal("sky.png"));


    private static List<OldLady> oldLadyList;
    private OldLadyFactory oldLadyFactory = new OldLadyFactory();

    private static List<Suitcase> suitcaseList;
    private SuitcaseFactory suitcaseFactory = new SuitcaseFactory();

    private static List<Coin> coinList;
    private CoinFactory coinFactory = new CoinFactory();

    private static List<TicketInspector> ticketInspectorList;
    private TicketInspectorFactory ticketInspectorFactory = new TicketInspectorFactory();

    private MyGame game;
    private Viewport gamePort;

    private static float SCREENWIDTH = 800;
    private static float SCREENHEIGHT = 600;
    private static int GROUNDHEIGHT = (int) SCREENHEIGHT/100;
    public static final int WORLD_WIDTH = 8000; // full game world width
    public final int WORLD_HEIGHT = 800; // keep same height as camera
    private final int GROUND_HEIGHT = 50;
    private BitmapFont coinFont;
    private GlyphLayout coinLayout;

    public GameScreen(MyGame game) {
        this.game = game;
        camera = new OrthographicCamera();
        camera.setToOrtho(false, SCREENWIDTH, SCREENHEIGHT);
        camera.position.set(400, WORLD_HEIGHT / 2, 0); // start cam on left side
        gamePort = new FitViewport(1000, WORLD_HEIGHT, camera);

        this.player = new Player(1, GROUNDHEIGHT);
        this.controller = new GameController(player);

        suitcaseList = suitcaseFactory.generateItemsList(10);
        oldLadyList = oldLadyFactory.generateItemsList(10);
        coinList = coinFactory.generateItemsList(20);
        ticketInspectorList = ticketInspectorFactory.generateItemsList(10);

        coinFont = new BitmapFont();
        coinFont.getData().setScale(2);
        coinLayout = new GlyphLayout();
    }

    @Override
    public void show() {
    }

    @Override
    public void render(float deltaTime) {
        Gdx.gl.glClearColor(173.0f/255.0f, 216.0f/255.0f, 231.0f/255.0f, 1.0f);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        controller.update(deltaTime);

        updateCamera();

        gamePort.apply();
        game.batch.setProjectionMatrix(camera.combined);

        game.batch.begin();
        drawRollingBackround();
        player.render(game.batch);
        oldLadyFactory.render(game.batch);
        suitcaseFactory.render(game.batch);
        coinFactory.render(game.batch);
        ticketInspectorFactory.render(game.batch);

        float textX = camera.position.x - camera.viewportWidth / 2 + 20;
        float textY = camera.position.y + camera.viewportHeight / 2 - 20;
        coinLayout.setText(coinFont, "Coins: " + Coin.getCoinCounter());
        coinFont.setColor(Color.GOLD);
        coinFont.draw(game.batch, coinLayout, textX, textY);

        player.render(game.batch);
        game.batch.end();
    }

    private void drawRollingBackround(){
        float backroundRatio = background.getWidth() / (float) background.getHeight();
        float backroundHeight = gamePort.getWorldHeight() / 2;
        float backroundWidth = backroundHeight * backroundRatio;

        int numBackrounds = (int) Math.ceil(WORLD_WIDTH/backroundWidth);

        for (int i = 0; i < numBackrounds; i ++) {

            float currentWidth = i * backroundWidth;
            game.batch.draw(sky, currentWidth, WORLD_HEIGHT - sky.getHeight(), sky.getWidth(), sky.getHeight());
            //check if end of game
            if ((currentWidth + backroundWidth)> WORLD_WIDTH){
                float remainingWidth = WORLD_WIDTH - currentWidth;
                game.batch.draw(background, currentWidth, 0, remainingWidth, backroundHeight);
            }
            game.batch.draw(background, currentWidth,0, backroundWidth, backroundHeight);
        }
    }

    private void updateCamera(){
        if (player.getPosition().x() > camera.position.x) {
            camera.position.x = player.getPosition().x();
        }
        clampCamera();
        camera.update();
    }

    /**
     * @return posisjonen camera er på nå
     */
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
        background.dispose(); // dispose of the background texture so it doesn't take up memory
        sky.dispose();
        player.dispose();
        coinFont.dispose();
    }

    /**
     * @return the screenheight
     */
    public static float getScreenHeight() {return SCREENHEIGHT;}

    /**
     * @return the screenwidth
     */
    public static float getScreenWidth() {return SCREENWIDTH;}

    /**
     * @return the groundheight
     */
    public static float getGroundHight() {return GROUNDHEIGHT; }

    /**
     * @return the total width of the game world.
     */
    public static float getWolrdWidth() {return WORLD_WIDTH;}

    /**
     * @return the height of the ground in the game world.
     */
    public static float getGroundHeight() {return GROUNDHEIGHT; }

    /**
     * @return a list of all OldLady obstacles currently in the game.
     */
    public static List<OldLady> getOldLadyList() {return oldLadyList;}

    /**
     * @return a list of all Suitcase obstacles currently in the game.
     */
    public static List<Suitcase> getSuitcaseList(){return suitcaseList;}


    /**
     * Sets the list of Suitcase obstacles in the game.
     * @param list the new list of Suitcase objects.
     */
    public static void setSuitcaseList(List<Suitcase> list) {suitcaseList = list;}

    /**
     * @return a list of all Coins currently in the game.
     */
    public static List<Coin> getCoinList(){return coinList;}

    /**
     * @return a list of all TicketInspector in the game
     */
    public static List<TicketInspector> getTicketInspectorList(){return ticketInspectorList;}



}
