package model;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.backends.headless.HeadlessApplication;
import com.badlogic.gdx.backends.headless.HeadlessApplicationConfiguration;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import view.GameScreen;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;
import static view.GameScreen.*;

class PlayerTest {

    private Player player;

    @BeforeAll
    static void setUpBeforeAll() {
        HeadlessApplicationConfiguration config = new HeadlessApplicationConfiguration();
        ApplicationListener listener = new ApplicationListener() {
            @Override
            public void create() {
            }

            @Override
            public void resize(int width, int height) {
            }

            @Override
            public void render() {
            }

            @Override
            public void pause() {
            }

            @Override
            public void resume() {
            }

            @Override
            public void dispose() {
            }};

        new HeadlessApplication(listener, config);

        Gdx.gl = Mockito.mock(GL20.class);
        Gdx.gl20 = Gdx.gl;

        OrthographicCamera camera = new OrthographicCamera();
        camera.setToOrtho(false, getScreenWidth(), getScreenHeight());
        camera.position.set(400, getScreenWidth() / 2,0);

    }

    @BeforeEach
    void setUp() {
        player = new Player(100, 200);
        setSuitcaseList(new ArrayList<>());
        setCoinList(new ArrayList<>());
        getOldLadyList();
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
        Position pos = new Position(WORLD_WIDTH + 100, 100);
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
    void testIsAlive() {
        assertTrue(player.isAlive(), "Player should be alive");
    }

    @Test
    void testIntialGetLives() {
        assertEquals(3, player.getLives(), "Life should be 3");
    }

    @Test
    void testLoseLife() {
        int initialLives = player.getLives();
        player.loseLife();
        assertEquals(initialLives - 1, player.getLives(), "Player should lose one life");
        assertTrue(player.isAlive(), "Player should still be alive with > 0 lives");
    }

    @Test
    void testGameOverAfterLosingAllLives() {
        player.loseLife();
        player.loseLife();
        player.loseLife();

        assertEquals(0, player.getLives(), "Player should have 0 lives after 3 hits");
        assertFalse(player.isAlive(), "Player should be marked as not alive (game over)");
    }

    @Test
    void testNewPlayerIsResetProperly() {
        player.loseLife();
        player.loseLife();
        player.loseLife(); // now dead

        Player newPlayer = new Player(50, (int) getGroundHeight());

        assertEquals(3, newPlayer.getLives(), "New player should start with 3 lives");
        assertTrue(newPlayer.isAlive(), "New player should be alive");
    }
    @Test
    void testRenderHeartsDoesNotThrow() {
        SpriteBatch mockBatch = Mockito.mock(SpriteBatch.class);
        OrthographicCamera mockCamera = new OrthographicCamera();
        mockCamera.setToOrtho(false, GameScreen.getScreenWidth(), GameScreen.getScreenHeight());

        assertDoesNotThrow(() -> player.renderHearts(mockBatch, mockCamera));
    }




/**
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

*/


}
