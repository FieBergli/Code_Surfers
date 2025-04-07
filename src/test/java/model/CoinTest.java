package model;

import static org.junit.jupiter.api.Assertions.*;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.backends.headless.HeadlessApplication;
import com.badlogic.gdx.backends.headless.HeadlessApplicationConfiguration;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import model.powerUps.Coin;
import org.junit.jupiter.api.*;
import org.mockito.Mockito;
import view.GameScreen;

import java.util.ArrayList;

/**
 * Test class for implementation of coins og coin counter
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
        coin = new Coin(new Position(100, 200));
        GameScreen.setCoinList(new ArrayList<>());
    }

    @Test
    void testInitialPosition() {
        assertEquals(100, coin.getPosition().x());

        float expectedY = GameScreen.getGroundHeight() + 50;
        assertEquals(expectedY, coin.getPosition().y());
    }

    @Test
    void testCoinCollection() {
        int initialCounter = Coin.getCoinCounter();
        coin.collectCoin();

        assertEquals(initialCounter + 10, Coin.getCoinCounter(), "Coin counter should increase by 1 after collecting a coin.");
    }

    @Test
    void testCoinPositionAfterInstantiation() {
        Position pos = new Position(150, 300);
        Coin newCoin = new Coin(pos);

        assertEquals(150, newCoin.getPosition().x(), "Coin's X position should match the given position.");
        assertEquals(GameScreen.getGroundHeight() + 50, newCoin.getPosition().y(), "Coin's Y position should be adjusted to ground height + offset.");
    }

    @Test
    void testCoinDoesNotMove() {
        Position initialPosition = coin.getPosition();

        for (int i = 0; i < 10; i++) {
        }

        assertEquals(initialPosition.x(), coin.getPosition().x(), "Coin's X position should remain unchanged.");
        assertEquals(initialPosition.y(), coin.getPosition().y(), "Coin's Y position should remain unchanged.");
    }

    @Test
    void testCoinWidthAndHeight() {
        assertEquals(coin.getWidth(), GameScreen.getScreenWidth() / 12, "Width should match the expected width.");
        assertEquals(coin.getHeight(), GameScreen.getScreenHeight() / 12, "Height should match the expected height.");
    }

    @Test
    void testCoinMove() {
        Position initialPosition = coin.getPosition();
        boolean moved = coin.move();

        assertFalse(moved, "move() should return false as coins do not move.");
        assertEquals(initialPosition.x(), coin.getPosition().x(), "Coin's X position should remain unchanged.");
        assertEquals(initialPosition.y(), coin.getPosition().y(), "Coin's Y position should remain unchanged.");
    }

    @Test
    void testCollisionWithCoin() {
        Coin coin = new Coin(new Position(100, (int) GameScreen.getGroundHeight() + 50));
        GameScreen.getCoinList().add(coin);

        HitBox hitBox = new HitBox(new Position(100, (int) GameScreen.getGroundHeight() + 50), (int) coin.getWidth(), (int) coin.getHeight());

        int initialCoinCounter = Coin.getCoinCounter();

        CommonLogic commonLogic = new CommonLogic();
        boolean collided = commonLogic.collisionWithCoin(hitBox);

        assertTrue(collided, "Collision should be detected.");
        assertFalse(GameScreen.getCoinList().contains(coin), "Coin should be removed from the game.");
        assertEquals(initialCoinCounter + 10, Coin.getCoinCounter(), "Coin counter should increase after collecting a coin.");
    }

    @Test
    void testGetTextureNotNull() {
        assertNotNull(coin.getTexture(), "Coin texture should not be null.");
    }

    @Test
    void testGetHitBoxNotNull() {
        assertNotNull(coin.getHitBox(), "HitBox should not be null.");
    }


}
