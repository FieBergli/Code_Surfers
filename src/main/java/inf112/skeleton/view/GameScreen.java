//package inf112.skeleton.view;
//
//import com.badlogic.gdx.Gdx;
//import com.badlogic.gdx.Screen;
//import com.badlogic.gdx.graphics.OrthographicCamera;
//import com.badlogic.gdx.graphics.Texture;
//import com.badlogic.gdx.graphics.g2d.BitmapFont;
//
//import com.badlogic.gdx.utils.viewport.FitViewport;
//import com.badlogic.gdx.utils.viewport.Viewport;
//import inf112.skeleton.model.*;
//import inf112.skeleton.model.OldLady;
//import org.lwjgl.opengl.GL20;
//import inf112.skeleton.app.MyGame;
//
//public class GameScreen implements Screen {
//    private OrthographicCamera camera; // bruker for å lage 2D 'kamera' kontrollerer hva som vises på skjerm
//    // private GameController controller;
//    // private Ground ground;
//    // private Texture backround;
//    private static float screenWidth = 800;
//    private static float screenHeight = 600;
//    public static Texture playerTexture = new Texture(Gdx.files.internal("obligator.png"));
//    private Texture backround = new Texture(Gdx.files.internal("ground.png"));
//
//    private Texture suitcasePicture = new Texture(Gdx.files.internal("suitcase.png"));
//    private Suitcase suitcase = new Suitcase(new Position(500,50));;
//
//    private Texture oldLadyPicture = new Texture(Gdx.files.internal("oldlady.png"));
//    private OldLady oldLady= new OldLady(new Position(300,50), 200, 20);
//
//    private BitmapFont font = new BitmapFont();
//    private MyGame game;
//    private Viewport gamePort;
//
//    public GameScreen(MyGame game) {
//        this.game = game;
//        camera = new OrthographicCamera();
//        camera.setToOrtho(false, screenWidth, screenHeight);
//        gamePort = new FitViewport(1000, 800, camera);
//        gamePort.apply();
//
//
//        /*
//         * backround = new Texture(Gdx.files.internal("ground.png"));
//         * player = new Player(100, 100);
//         * ground = new Ground(0, 0, screenWidth, 50); // Bakken starter på y=50
//         * controller = new GameController(player, ground);
//         *
//         */
//
//    }
//
//    @Override
//    public void show() {
//
//    }
//
//    @Override
//    public void render(float deltaTime) {
//        // controller.handleInput(deltaTime);
//        Gdx.gl.glClearColor(173.0f/255.0f, 216.0f/255.0f, 231.0f/255.0f, 1.0f);
//        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
//        gamePort.apply();
//        game.batch.setProjectionMatrix(camera.combined);
//        game.batch.begin();
//
//        float backroundRatio = backround.getWidth() / (float) backround.getHeight();
//        float backroundHeight = gamePort.getWorldHeight()/2;
//        float backroundWidth = backroundHeight * backroundRatio;
//
//        game.batch.draw(backround,(gamePort.getWorldWidth() - backroundWidth)/2, 0, backroundWidth, backroundHeight);
//        game.batch.draw(playerTexture, 0, 0);
//
//        // Tegner en koffert på gitt posisjon
//        game.batch.draw(suitcasePicture, suitcase.getPosition().getX(), suitcase.getPosition().getY(), suitcase.getWidth() ,suitcase.getHeight());
//
//        // Tegner en gammel dame på gitt posisjon
//        game.batch.draw(oldLadyPicture, oldLady.getPosition().getX(), oldLady.getPosition().getY(), oldLady.getWidth() ,oldLady.getHeight());
//        oldLady.move(0.23F);
//        game.batch.end();
//
//        game.batch.setProjectionMatrix(camera.combined);
//
//
//        // shapeRenderer.rect(player.getX(), player.getY(), 50, 50);
//        // Tegn spilleren
//        // player.render(game.batch);
//        // shapeRenderer.rect(player.getX(), player.getY(), 50, 50);
//        // Tegn bakken
//        // ground.render(game.batch);
//
//    }
//
//    @Override
//    public void resize(int width, int height) {
//        gamePort.update(width, height, true);
//        camera.position.set(camera.viewportWidth / 2, camera.viewportHeight / 2, 0);
//    }
//
//    @Override
//    public void pause() {
//    }
//
//    @Override
//    public void resume() {
//    }
//
//    @Override
//    public void hide() {
//    }
//
//    @Override
//    public void dispose() {
//        // batch.dispose();
//        // backround.dispose();
//        // player.dispose();
//    }
//
//    public static float getScreenHeight() {
//        return screenHeight;
//    }
//
//    public static float getScreenWidth() {
//        return screenWidth;
//    }
//}
