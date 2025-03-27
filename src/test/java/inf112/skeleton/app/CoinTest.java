package inf112.skeleton.app;

import static org.junit.jupiter.api.Assertions.*;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Files;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.backends.headless.HeadlessApplication;
import com.badlogic.gdx.backends.headless.HeadlessApplicationConfiguration;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import model.Position;
import model.powerUps.Coin;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.mockito.Mockito;
import view.GameScreen;

/**
 * Testklasse for implementasjonen av coins og coincounter
 */
public class CoinTest {

    private Coin coin;

    @BeforeAll
    static void setUpBeforeAll() {
        HeadlessApplicationConfiguration config = new HeadlessApplicationConfiguration();
        ApplicationListener listener = new ApplicationListener() {
            @Override
            public void create() {
                // TODO Auto-generated method stub
            }

            @Override
            public void resize(int width, int height) {
                // TODO Auto-generated method stub
            }

            @Override
            public void render() {
                // TODO Auto-generated method stub
            }

            @Override
            public void pause() {
                // TODO Auto-generated method stub
            }

            @Override
            public void resume() {
                // TODO Auto-generated method stub
            }

            @Override
            public void dispose() {
                // TODO Auto-generated method stub
            }};
        new HeadlessApplication(listener, config);

        Gdx.gl = Mockito.mock(GL20.class);
        Gdx.gl20 = Gdx.gl;

        GameScreen.camera = new OrthographicCamera();
        GameScreen.camera.setToOrtho(false, GameScreen.getScreenWidth(), GameScreen.getScreenHeight());
        GameScreen.camera.position.set(400,GameScreen.getScreenWidth() / 2,0);

    }

    @BeforeEach
    void setUp() {
        // Mock GameScreen
        GameScreen mockScreen = Mockito.mock(GameScreen.class);
        Mockito.when(GameScreen.getGroundHight()).thenReturn(150F);

        coin = new Coin(new Position(100, 200));
    }

    @Test
    void testInitialPosition() {
        assertEquals(100, coin.getPosition().x());

        float expectedY = GameScreen.getGroundHight() + 50;
        assertEquals(expectedY, coin.getPosition().y());
    }
    
}
