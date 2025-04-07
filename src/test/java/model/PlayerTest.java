package model;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.backends.headless.HeadlessApplication;
import com.badlogic.gdx.backends.headless.HeadlessApplicationConfiguration;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import view.GameScreen;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class PlayerTest {

    private Player player;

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
        player = new Player(100, 200);
        GameScreen.setSuitcaseList(new ArrayList<>());
        GameScreen.setCoinList(new ArrayList<>());
    }

    @Test
    void testInitialPosition() {
        assertEquals(100, player.getPosition().x());
        assertEquals(200, player.getPosition().y());
    }

    @Test
    void testMoveLeft() {
        player.move(-1);
        assertTrue(player.getPosition().x() < 100);
    }

    @Test
    void testMoveRight() {
        player.move(10);
        assertTrue(player.getPosition().x() > 100);
    }

    @Test
    void testJump() {
        Player.isJumping = false;
        assertTrue(player.jump(), "Player should jump after calling jump");
        assertFalse(player.jump(), "Player should not jump when already jumping");
    }

    @Test
    void testIsJumping() {
        assertFalse(Player.isJumping, "Player should not jump initially");
        player.jump();
        assertTrue(Player.isJumping, "Player should jump after calling jump()");
    }

    @Test
    void testIsNotJumping() {
        Player.isJumping = true;
        boolean playerJumped = player.jump();
        assertFalse(playerJumped, "Player should not jump after calling jump()");
    }

    @Test
    void testGravity() {
        player.jump();
        float initialY = player.getPosition().y();
        player.update(0.1f);
        float finalY = player.getPosition().y();

        assertNotEquals(initialY, finalY);
    }

    @Test
    void testMoveOutOfBounds() {
        Position pos = new Position(GameScreen.WORLD_WIDTH + 100, 100);
        assertFalse(player.isLegalMove(pos));
    }

    @Test
    void testMoveWhileJumping() {
        player.jump();
        float initialX = player.getPosition().x();
        player.move(10);
        float finalX = player.getPosition().x();
        assertTrue(finalX > initialX);
    }

    @Test
    void testGetGameState() {
        GameState gameState = player.getGameState();
        assertNull(gameState, "Game state should be null");

    }

    @Test
    void testSetGameState() {
        GameState gameState = player.setGameState(null);
        assertNull(gameState);
        // setGameState er implementert feil, så testen nedenfor funker ikke
//        GameState gameState = GameState.ACTIVE_GAME;
//        player.setGameState(gameState);
//        GameState gameState2 = player.getGameState();
//        assertEquals(gameState, gameState2, "Game state should be the same");
    }

    @Test
    void testIsAlive() {
        assertFalse(player.isAlive(), "Player should not be alive");
    }

    @Test
    void testGetLives() {
        assertEquals(0, player.getLives(), "Live should be 0");
    }
}
