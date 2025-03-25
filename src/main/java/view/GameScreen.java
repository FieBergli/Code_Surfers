package view;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import controller.GameController;
import model.Player;
import model.*;
import model.OldLady;
import org.lwjgl.opengl.GL20;
import app.MyGame;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

public class GameScreen implements Screen {
    private static OrthographicCamera camera; // used to make 2D 'camera' controls what is shown on screen
    private Player player;
    private GameController controller;

    private Texture background = new Texture(Gdx.files.internal("bybanePink.png"));
    private Texture sky = new Texture(Gdx.files.internal("sky.png"));

    private Texture suitcasePicture = new Texture(Gdx.files.internal("suitcase.png"));
    private Suitcase suitcase = new Suitcase(new Position(300, 10));
    private static List<Suitcase> suitcases = new ArrayList<>();
    private Texture oldLadyPicture = new Texture(Gdx.files.internal("oldlady.png"));
    private List<OldLady> oldLadys = new ArrayList<>();

    private MyGame game;
    private Viewport gamePort;

    private static float SCREENWIDTH = 800;
    private static float SCREENHEIGHT = 600;
    private static int GROUNDHEIGHT = (int) SCREENHEIGHT/100;
    public static final int WORLD_WIDTH = 8000; // full game world width
    public final int WORLD_HEIGHT = 800; // keep same height as camera
    private final int GROUND_HEIGHT = 50;

    public GameScreen(MyGame game) {
        this.game = game;
        camera = new OrthographicCamera();
        camera.setToOrtho(false, SCREENWIDTH, SCREENHEIGHT);
        camera.position.set(400, WORLD_HEIGHT / 2, 0); // start cam on left side
        gamePort = new FitViewport(1000, WORLD_HEIGHT, camera);

        this.player = new Player(1, GROUNDHEIGHT);
        this.controller = new GameController(player);
        generateSuitcases(10);
        generateOldLadys();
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
        drawObstacle();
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

    private void drawObstacle(){
        for (Suitcase s : suitcases) {
            game.batch.draw(suitcasePicture, s.getPosition().getX(), s.getPosition().getY(), suitcase.getWidth() ,suitcase.getHeight());
        }

        for (OldLady ol : oldLadys) {
            game.batch.draw(oldLadyPicture, ol.getPosition().getX(), ol.getPosition().getY(), ol.getWidth() ,ol.getHeight());
            ol.move();
        }
    }

    private void generateSuitcases(int count) {
        int lastX = 800;
        int minDistance = 300;

        for (int i = 0; i < count; i ++) {
            int x = lastX + ThreadLocalRandom.current().nextInt(minDistance, lastX);
            int y = suitcase.getPosition().getY();
            suitcases.add(new Suitcase(new Position(x, y)));
            lastX = x;
        }
    }

    private void generateOldLadys() {
        int lastX = (int) SCREENWIDTH;
        int minDistance = 700;
        Random rand = new Random();

        for (int i = 0; i < 10; i ++) {
            int x = lastX + rand.nextInt(minDistance, lastX);
            int y = (int) getGroundHeight();
            Position position = new Position(x, y);
            int distance = rand.nextInt(300, 800);
            OldLady oldLady1 = new OldLady(position, distance, rand.nextInt(1,3));
            oldLadys.add(oldLady1);
            minDistance = distance;
            lastX = x;
        }
    }

    public static List<Suitcase> getSuitcases() {
        return suitcases;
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
        background.dispose(); // dispose of the background texture so it doesn't take up memory
        sky.dispose();
        player.dispose();
    }

    public static float getScreenHeight() {return SCREENHEIGHT;}

    public static float getScreenWidth() {return SCREENWIDTH;}

    public static float getGroundHeight() {return GROUNDHEIGHT; }

    public static float getWorldWidth() {return WORLD_WIDTH;}
}
