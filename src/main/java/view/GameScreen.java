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
import controller.GenerateSounds;
import model.GenerateGameObjects;
import model.Player;
import model.obstacle.*;
import org.lwjgl.opengl.GL20;
import app.MyGame;
import model.power_ups.*;
import model.GameState;
import java.util.List;

public class GameScreen implements Screen {
    public static final OrthographicCamera CAMERA = new OrthographicCamera();

    private static Player player;
    private GameController controller;

    private final Texture gameBackground = new Texture(Gdx.files.internal("bybanePink.png"));
    private final Texture sky = new Texture(Gdx.files.internal("sky.png"));
    private final Texture playAgainButton = new Texture("play-again.png");
    private final Texture startButton = new Texture("start.png");
    private final Texture welcomeScreen = new Texture("WelcomeScreen.png");
    private final Texture fleslandSign = new Texture("fleslandSign.png");


    private final GenerateGameObjects generateGameObjects = new GenerateGameObjects();

    private static List<OldLady> oldLadyList;
    private static List<Suitcase> suitcaseList;
    private static List<Coin> coinList;
    private static List<JumpingShoes> jumpingShoesList;
    private static List<TicketInspector> ticketInspectorList;

    private final Render render = new Render();

    private final Viewport gamePort;
    private GameState currentGameState = GameState.WELCOME_SCREEN;

    private static final float SCREEN_WIDTH = 800;
    private static final float SCREEN_HEIGHT = 600;
    public static final int WORLD_WIDTH = 16000;
    public static final int WORLD_HEIGHT = 800;
    private static int groundHeight = resetGroundHeight();

    private final BitmapFont coinFont;
    private final GlyphLayout coinLayout;

    private final int buttonX;
    private final int buttonY;
    private static final int BUTTON_WIDTH = 250;
    private static final int BUTTON_HEIGHT = 120;
    private final BitmapFont InstructionFont = new BitmapFont();
    private final BitmapFont textFont = new BitmapFont();
    private GlyphLayout layout = new GlyphLayout();
    private final GenerateSounds generateSounds = new GenerateSounds();


    /**
     * GameScreen constructor that initiates a game
     *
     * @param game the game
     */
    public GameScreen(MyGame game) {
        CAMERA.setToOrtho(false, SCREEN_WIDTH, SCREEN_HEIGHT);
        CAMERA.position.set(400, (float) WORLD_HEIGHT / 2, 0); // start cam on left side
        gamePort = new FitViewport(1000, WORLD_HEIGHT, CAMERA);

        player = new Player(1, groundHeight);
        this.controller = new GameController(player);

        generateGameObjects.initiateGameObjects();

        coinFont = new BitmapFont();
        coinFont.getData().setScale(2);
        coinLayout = new GlyphLayout();

        buttonX = (Gdx.graphics.getWidth() - BUTTON_WIDTH) / 2;
        buttonY = (Gdx.graphics.getHeight() - BUTTON_HEIGHT) / 3;


    }

    private void startNewGame() {
        player.dispose();
        player = new Player(1, groundHeight);
        this.controller = new GameController(player);
        generateGameObjects.initiateGameObjects();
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

            case YOU_WIN:
                renderYouWinScreen();
                break;
        }
    }

    private void renderWelcomeScreen() {
        MyGame.batch.begin();
        MyGame.batch.draw(welcomeScreen, 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
        MyGame.batch.draw(startButton, buttonX, buttonY, BUTTON_WIDTH, BUTTON_HEIGHT);

        textFont.getData().setScale(5f);
        textFont.setColor(Color.GOLD);
        textFont.draw(MyGame.batch, "Bybane Surfers", buttonX - 100, buttonY + 400);

        InstructionFont.getData().setScale(1.5f);
        InstructionFont.setColor(Color.WHITE);
        float startY = buttonY - 50;
        float lineSpacing = 30;

        String[] instructions = {
                "Use arrow keys to move, upwards to jump",
                "Avoid obstacles and collect coins, get to the end of the Bybane",
                "Make sure to have enough coins to pass the Ticket Inspector"
        };

        for (int i = 0; i < instructions.length; i++) {
            String text = instructions[i];
            layout.setText(InstructionFont, text);
            float textX = (CAMERA.viewportWidth - layout.width) / 2;
            float textY = startY - i * lineSpacing;
            InstructionFont.draw(MyGame.batch, layout, textX, textY);
        }
        MyGame.batch.end();

        checkButtonClicked(() -> { Coin.resetCoinCounter(); currentGameState = GameState.ACTIVE_GAME; });
    }

    private void setupGameEndScreen(Texture background) {
        CAMERA.setToOrtho(false, SCREEN_WIDTH, SCREEN_HEIGHT);
        CAMERA.position.set(SCREEN_WIDTH / 2f, SCREEN_HEIGHT / 2f, 0);
        CAMERA.update();
        gamePort.update(Gdx.graphics.getWidth(), Gdx.graphics.getHeight(), true);
        gamePort.apply();
        MyGame.batch.setProjectionMatrix(CAMERA.combined);

        MyGame.batch.begin();
        MyGame.batch.draw(background, 0, 0, Gdx.graphics.getWidth(), Gdx.graphics.getHeight());
    }

    private void renderGameOverScreen() {
        setupGameEndScreen(sky);

        String gameOverText = "GAME OVER";
        textFont.getData().setScale(5f);
        textFont.setColor(Color.RED);

        layout.setText(textFont, gameOverText);
        float textX = (Gdx.graphics.getWidth() - layout.width) / 2;
        float textY = buttonY + BUTTON_HEIGHT + 100;
        textFont.draw(MyGame.batch, layout, textX, textY);

        MyGame.batch.draw(playAgainButton, buttonX, buttonY, BUTTON_WIDTH, BUTTON_HEIGHT);
        MyGame.batch.end();

        checkButtonClicked(() -> { startNewGame(); currentGameState = GameState.ACTIVE_GAME; });
    }

    private void renderYouWinScreen() {
        setupGameEndScreen(welcomeScreen);

        float blinkTime = (float) Math.sin(System.currentTimeMillis() / 200.0);
        textFont.getData().setScale(5);

        String winText = "YOU WON!";
        layout.setText(textFont, winText);
        float textX = (Gdx.graphics.getWidth() - layout.width) /2f;
        float textY = buttonY + BUTTON_HEIGHT + 100;

        textFont.setColor(1f, 0.84f, 0f, 0.5f + 0.5f * blinkTime);
        textFont.draw(MyGame.batch, layout, textX, textY);

        int coinsEarned = Coin.getCoinCounter();
        String coinText = "Coins collected: " + coinsEarned;

        coinFont.setColor(Color.GOLD);
        coinLayout.setText(coinFont, coinText);
        float coinTextX = (Gdx.graphics.getWidth() - coinLayout.width) / 2f;
        float coinTextY = buttonY + BUTTON_HEIGHT + 300;
        coinFont.draw(MyGame.batch, coinLayout, coinTextX, coinTextY);

        MyGame.batch.draw(playAgainButton, buttonX, buttonY, BUTTON_WIDTH, BUTTON_HEIGHT);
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

        render.renderHearts(MyGame.batch, CAMERA, player);
        render.renderOldLady(MyGame.batch);
        render.renderSuitcase(MyGame.batch);
        render.renderCoin(MyGame.batch);
        render.renderTicketInspector(MyGame.batch, player);
        render.renderJumpingShoes(MyGame.batch, player);
        player.render(MyGame.batch);

        float signX = WORLD_WIDTH - 300;
        float signY = getRoofHeight() + 50;
        MyGame.batch.draw(fleslandSign, signX, signY, 300, 200);


        float textX = CAMERA.position.x - CAMERA.viewportWidth / 2 + 20;
        float textY = CAMERA.position.y + CAMERA.viewportHeight / 2 - 20;
        coinLayout.setText(coinFont, "Coins: " + Coin.getCoinCounter());
        coinFont.setColor(Color.GOLD);
        coinFont.draw(MyGame.batch, coinLayout, textX, textY);

        MyGame.batch.end();

        if (!player.isAlive()) {
            currentGameState = GameState.GAME_OVER;
        }
        if (player.getPosition().x() + player.getWidth() / 2 > WORLD_WIDTH) {
            currentGameState = GameState.YOU_WIN;
            generateSounds.winSound();
        }
    }

    private void drawRollingBackground() {
        float backgroundRatio = gameBackground.getWidth() / (float) gameBackground.getHeight();
        float backgroundHeight = gamePort.getWorldHeight() / 2;
        float backgroundWidth = backgroundHeight * backgroundRatio;

        int numBackgrounds = (int) Math.ceil(WORLD_WIDTH / backgroundWidth);

        for (int i = 0; i < numBackgrounds; i ++) {
            float currentWidth = i * backgroundWidth;
            MyGame.batch.draw(sky, currentWidth, WORLD_HEIGHT - backgroundHeight, backgroundWidth, backgroundHeight);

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

            if (touchX >= buttonX && touchX <= buttonX + BUTTON_WIDTH &&
                    touchY >= buttonY && touchY <= buttonY + BUTTON_HEIGHT) {
                action.run();
            }
        }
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

    @Override public void show() {
        // does nothing
    }
    @Override public void pause() {
        // does nothing
    }
    @Override public void resume() {
        // does nothing
    }
    @Override public void hide() {
        // does nothing
    }

    @Override
    public void dispose() {
        gameBackground.dispose();
        sky.dispose();
        player.dispose();
        coinFont.dispose();
        playAgainButton.dispose();
        startButton.dispose();
        fleslandSign.dispose();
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
     * A method to get the list of Old Lady objects placed in the game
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
     * A method to get the list of suitcase objects placed in the game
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
     * A method to get the list of coin objects placed in the game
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
     * A method to get the list of jumpingShoes objects placed in the game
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
     * A method to get the list of TicketInspector objects placed in the game
     * @return a list of all TicketInspector in the game
     */
    public static List<TicketInspector> getTicketInspectorList() {
        return ticketInspectorList;
    }

    /**
     * Sets the list of ticket inspectors in the game
     * @param list the new list of ticket inspectors
     */
    public static void setTicketInspectorList(List<TicketInspector> list) {
        ticketInspectorList = list;
    }

    /**
     * @return the current player
     */
    public static Player getPlayer() {
        return player;
    }

}
