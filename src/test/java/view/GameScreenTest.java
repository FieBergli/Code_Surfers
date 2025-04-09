package view;

import app.MyGame;
import com.badlogic.gdx.Files;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Graphics;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

import model.GameState;
import org.mockito.Mockito;

import java.lang.reflect.Method;

class GameScreenTest {

    private GameState gameState;

    @BeforeEach
    void setUp() {

    }

    @Test
    void welcomeScreenTest() {

    }

    @Test
    void testSetGroundHeight() {
        GameScreen.setGroundHeight(10);
        assertEquals(10, GameScreen.getGroundHeight());
    }

    @Test
    void testResetGroundHeight() {
        int resetValue = GameScreen.resetGroundHeight();
        assertEquals(6, resetValue);
        assertEquals(6, GameScreen.getGroundHeight());
    }

    @Test
    void testClampCamera() throws Exception {
//        GameScreen.CAMERA.setToOrtho(false, 800, 600);
//        GameScreen.CAMERA.position.x = 1000;
//        Method clampCamera = GameScreen.class.getDeclaredMethod("clampCamera");
//        clampCamera.setAccessible(true);
//        clampCamera.invoke(new GameScreen(new MyGame()));
//        assertTrue(GameScreen.getCameraX() <= GameScreen.getWorldWidth());
    }
}
