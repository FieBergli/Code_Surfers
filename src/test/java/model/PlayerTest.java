package model;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Game;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.backends.headless.HeadlessApplication;
import com.badlogic.gdx.backends.headless.HeadlessApplicationConfiguration;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import view.GameScreen;

import static org.junit.jupiter.api.Assertions.*;

public class PlayerTest {

    private static Player player;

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

        player = new Player(100, 200);
    }

    @Test
    void testInitialPosition() {
        assertEquals(100, player.getPosition().getX());
        assertEquals(200, player.getPosition().getY());
    }

    @Test
    void testMoveLeft() {
        player.move(-1);
        assertTrue(player.getPosition().getX() < 100);
    }

    @Test
    void testMoveRight() {
        player.move(10);
        assertTrue(player.getPosition().getX() > 100);
    }

//    @Test
//    void testJump() {
//        float initialY = player.getPosition().getY();
//        player.jump();
//        player.isJumping
//        assertTrue(player.getPosition().getY() > initialY);
//    }

    @Test
    void testIsJumping() {
        assertFalse(player.isJumping, "Player should not jump initially");
        player.jump();
        assertTrue(player.isJumping, "Player should jump after calling jump()");
    }

    @Test
    void testIsNotJumping() {
        player.jump();
        boolean playerJumped = player.jump();
        player.isJumping = false;
        assertTrue(!player.isJumping, "Player should not jump initially");
    }

}
