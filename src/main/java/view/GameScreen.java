package view;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import controller.GameController;
import model.Player;
import model.obstacle.*;
import org.lwjgl.opengl.GL20;
import app.MyGame;
import model.powerUps.*;
import model.GameState;

import java.util.ArrayList;
import java.util.List;


public class GameScreen implements Screen {
    public static final OrthographicCamera CAMERA = new OrthographicCamera();

    private static Player player;
    private GameController controller;

    private final Texture gameBackground = new Texture(Gdx.files.internal("bybanePink.png"));
    private final Texture sky = new Texture(Gdx.files.internal("sky.png"));
    private final Texture playAgainButton = new Texture("play-again.png");
    private final Texture startButton = new Texture("start.png");

    private final OldLadyFactory oldLadyFactory = new OldLadyFactory();
    private final SuitcaseFactory suitcaseFactory = new SuitcaseFactory();
    private final CoinFactory coinFactory = new CoinFactory();
    private final TicketInspectorFactory ticketInspectorFactory = new TicketInspectorFactory();
    private final JumpingShoesFactory jumpingShoesFactory = new JumpingShoesFactory();

    private static List<OldLady> oldLadyList;
    private static List<Suitcase> suitcaseList;
    private static List<Coin> coinList;
    private static List<JumpingShoes> jumpingShoesList;

    private final Render render = new Render();

    private static List<TicketInspector> ticketInspectorList;

    private final Viewport gamePort;
    private GameState currentGameState = GameState.WELCOME_SCREEN;

    private static final float SCREEN_WIDTH = 800;
    private static final float SCREEN_HEIGHT = 600;
    public static final int WORLD_WIDTH = 16000;
    public final int WORLD_HEIGHT = 800;
    private static int groundHeight = resetGroundHeight();

    private final BitmapFont coinFont;
    private final GlyphLayout coinLayout;

    private final int buttonX;
    private final int buttonY;
    private static final int buttonWidth = 250;
    private static final int buttonHeight = 120;

    /**
     * GameScreen constructor that initiates a game
     *
     * @param game the game
     */
    public GameScreen(MyGame game) {
        CAMERA.setToOrtho(false, SCREEN_WIDTH, SCREEN_HEIGHT);
        CAMERA.position.set(400, (float) WORLD_HEIGHT / 2, 0); // start cam on left side
        gamePort = new FitViewport(1000, WORLD_HEIGHT, CAMERA);

        this.player = new Player(1, groundHeight);
        this.controller = new GameController(player);

        initiateGameObjects();

        coinFont = new BitmapFont();
        coinFont.getData().setScale(2);
        coinLayout = new GlyphLayout();

        buttonX = (Gdx.graphics.getWidth() - buttonWidth) / 2;
        buttonY = (Gdx.graphics.getHeight() - buttonHeight) / 3;
    }


    private void startNewGame() {
        this.player.dispose();
        this.player = new Player(1, groundHeight);
        this.controller = new GameController(player);
        initiateGameObjects();
        Coin.resetCoinCounter();
    }

    @Override
    public void render(float deltaTime) {
        ScreenUtils.clear(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        switch (currentGameState) {
            case WELCOME_SCREEN:
                renderWelcomeScreen();
                break;

            case ACTIVE_GAME:
                renderGameScreen(deltaTime);
                break;

            case GAME_OVER:
                renderGameOverScreen();
                break;
        }
    }

    private void renderWelcomeScreen() {
        MyGame.batch.begin();
        MyGame.batch.draw(sky, 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        MyGame.batch.draw(startButton, buttonX, buttonY, buttonWidth, buttonHeight);
        MyGame.batch.end();

        checkButtonClicked(() -> { Coin.resetCoinCounter(); currentGameState = GameState.ACTIVE_GAME; });
    }

    private void renderGameOverScreen() {
        CAMERA.setToOrtho(false, SCREEN_WIDTH, SCREEN_HEIGHT);
        CAMERA.position.set(SCREEN_WIDTH / 2f, SCREEN_HEIGHT / 2f, 0);
        CAMERA.update();
        gamePort.update(Gdx.graphics.getWidth(), Gdx.graphics.getHeight(), true);
        gamePort.apply();
        MyGame.batch.setProjectionMatrix(CAMERA.combined);

        MyGame.batch.begin();
        MyGame.batch.draw(sky, 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        MyGame.batch.draw(playAgainButton, buttonX, buttonY, buttonWidth, buttonHeight);
        MyGame.batch.end();

        checkButtonClicked(() -> { startNewGame(); currentGameState = GameState.ACTIVE_GAME; });
    }

    private void renderGameScreen(float deltaTime) {
        controller.update(deltaTime);
        updateCamera();

        gamePort.apply();
        MyGame.batch.setProjectionMatrix(CAMERA.combined);

        MyGame.batch.begin();
        drawRollingBackground();


        player.renderHearts(MyGame.batch, CAMERA);

        render.renderOldLady(MyGame.batch);
        render.renderSuitcase(MyGame.batch);
        render.renderCoin(MyGame.batch);
        render.renderTicketInspector(MyGame.batch);
        render.renderJumpingShoes(MyGame.batch);
        player.render(MyGame.batch);

        float textX = CAMERA.position.x - CAMERA.viewportWidth / 2 + 20;
        float textY = CAMERA.position.y + CAMERA.viewportHeight / 2 - 20;
        coinLayout.setText(coinFont, "Coins: " + Coin.getCoinCounter());
        coinFont.setColor(Color.GOLD);
        coinFont.draw(MyGame.batch, coinLayout, textX, textY);

        MyGame.batch.end();

        if (!player.isAlive()) {
            currentGameState = GameState.GAME_OVER;
        }
    }

    private void drawRollingBackground() {
        float backgroundRatio = gameBackground.getWidth() / (float) gameBackground.getHeight();
        float backgroundHeight = gamePort.getWorldHeight() / 2;
        float backgroundWidth = backgroundHeight * backgroundRatio;

        int numBackgrounds = (int) Math.ceil(WORLD_WIDTH / backgroundWidth);

        for (int i = 0; i < numBackgrounds; i ++) {
            float currentWidth = i * backgroundWidth;
            MyGame.batch.draw(sky, currentWidth, WORLD_HEIGHT - (float) sky.getHeight(), sky.getWidth(), sky.getHeight());

            if ((currentWidth + backgroundWidth) > WORLD_WIDTH){
                float remainingWidth = WORLD_WIDTH - currentWidth;
                MyGame.batch.draw(gameBackground, currentWidth, 0, remainingWidth, backgroundHeight);
            } else {
                MyGame.batch.draw(gameBackground, currentWidth, 0, backgroundWidth, backgroundHeight);
            }
        }
    }

    private void updateCamera() {
        if (player.getPosition().x() > CAMERA.position.x) {
            CAMERA.position.x = player.getPosition().x();
        }
        clampCamera();
        CAMERA.update();
    }

    private void clampCamera(){
        float halfViewportWidth = CAMERA.viewportWidth / 2;
        float maxCameraX = WORLD_WIDTH - halfViewportWidth;
        CAMERA.position.x = Math.max(halfViewportWidth, Math.min(CAMERA.position.x, maxCameraX));
    }

    private void checkButtonClicked(Runnable action) {
        if (Gdx.input.justTouched()) {
            int touchX = Gdx.input.getX();
            int touchY = Gdx.graphics.getHeight() - Gdx.input.getY();

            if (touchX >= buttonX && touchX <= buttonX + buttonWidth &&
                    touchY >= buttonY && touchY <= buttonY + buttonHeight) {
                action.run();
            }
        }
    }

    private void initiateGameObjects() {
        suitcaseList = suitcaseFactory.generateItemsList(20);
        coinList = coinFactory.generateItemsList(20);

        groundHeight = getRoofHeight();
        coinList.addAll(coinFactory.generateItemsList(20));
        groundHeight = resetGroundHeight();


        jumpingShoesList = jumpingShoesFactory.generateItemsList(2);

        ticketInspectorList = ticketInspectorFactory.generateItemsList(10);
        oldLadyList = oldLadyFactory.generateItemsList(10);
    }

    /**
     * @return the cameras position
     */
    public static float getCameraX() {
        return CAMERA.position.x;
    }

    @Override
    public void resize(int width, int height) {
        gamePort.update(width, height, true);
        CAMERA.position.set(CAMERA.viewportWidth / 2, CAMERA.viewportHeight / 2, 0);
    }

    @Override public void show() {}
    @Override public void pause() {}
    @Override public void resume() {}
    @Override public void hide() {}

    @Override
    public void dispose() {
        gameBackground.dispose();
        sky.dispose();
        player.dispose();
        coinFont.dispose();
        playAgainButton.dispose();
        startButton.dispose();
    }

    /**
     * @return the screen height
     */
    public static float getScreenHeight() {
        return SCREEN_HEIGHT;
    }

    /**
     * @return the screen width
     */
    public static float getScreenWidth() {
        return SCREEN_WIDTH;
    }

    /**
     * @return the total width of the game world.
     */
    public static float getWorldWidth() {
        return WORLD_WIDTH;
    }

    /**
     * @return the height of the ground in the game world.
     */
    public static float getGroundHeight() {
        return groundHeight;
    }

    /**
     * A method for the jumping-shoes power-up
     * when the "ground" needs to be the top of "bybanen"
     * @param groundHeight the new ground height
     */
    public static void setGroundHeight(int groundHeight) {
        GameScreen.groundHeight = groundHeight;
    }

    /**
     * A method to get where the y-coordinate roof of "bybanen" is
     */
    public static int getRoofHeight() {
        return (int) ((int) GameScreen.getScreenHeight()/1.55);
    }

    /**
     * A method to reset the Ground height
     *
     * @return the original ground height
     */
    public static int resetGroundHeight() {
        GameScreen.groundHeight = (int) SCREEN_HEIGHT / 100;
        return groundHeight;
    }

    /**
     * @return a list of all OldLady obstacles currently in the game.
     */
    public static List<OldLady> getOldLadyList() {
        return oldLadyList;
    }

    /**
     * Sets the list of OldLady obstacles in the game
     * @param list the new list of OldLady objects
     */
    public static void setOldLadyList(List<OldLady> list) {
        oldLadyList = list;
    }

    /**
     * @return a list of all Suitcase obstacles currently in the game.
     */
    public static List<Suitcase> getSuitcaseList() {
        return suitcaseList;
    }

    /**
     * Sets the list of Suitcase obstacles in the game.
     *
     * @param list the new list of Suitcase objects.
     */
    public static void setSuitcaseList(List<Suitcase> list) {
        suitcaseList = list;
    }

    /**
     * @return a list of all Coins currently in the game.
     */
    public static List<Coin> getCoinList() {
        return coinList;
    }


    /**
     * Sets the list of coins in the game.
     *
     * @param list the new list of coins
     */
    public static void setCoinList(List<Coin> list) {
        coinList = list;
    }

    /**
     * @return a list of all jumpingShoes currently in the game.
     */
    public static List<JumpingShoes> getJumpingShoesList() {
        return jumpingShoesList;
    }

    /**
     * Sets the list of jumping shoes in the game.
     * @param list the new list of jumping shoes
     */
    public static void setJumpingShoesList(List<JumpingShoes> list) {
        jumpingShoesList = list;
    }

    /**
     * @return a list of all TicketInspector in the game
     */
    public static List<TicketInspector> getTicketInspectorList() {
        return ticketInspectorList;
    }

    public static void setTicketInspectorList(List<TicketInspector> list) {
        ticketInspectorList = list;
    }

    public static Player getPlayer() {
        return player;
    }

}
