package controller;

import com.badlogic.gdx.Input;
import com.badlogic.gdx.Gdx;
import model.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class GameControllerTest {

    private Player player;
    private GameController controller;
    private Input inputMock;

    @BeforeEach
    public void setUp() {
        player = mock(Player.class);
        controller = new GameController(player);

        // Mock Gdx.input
        inputMock = mock(Input.class);
        setMockInput(inputMock);
    }

    private void setMockInput(Input input) {
        try {
            java.lang.reflect.Field inputField = Gdx.class.getDeclaredField("input");
            inputField.setAccessible(true);
            inputField.set(null, input);
        } catch (Exception e) {
            throw new RuntimeException("Failed to mock Gdx.input", e);
        }
    }

    @Test
    void testHandleInput_MoveLeft() {
        when(inputMock.isKeyPressed(Input.Keys.LEFT)).thenReturn(true);
        when(inputMock.isKeyPressed(Input.Keys.RIGHT)).thenReturn(false);
        when(inputMock.isKeyPressed(Input.Keys.UP)).thenReturn(false);
        when(inputMock.isKeyPressed(Input.Keys.SPACE)).thenReturn(false);

        controller.handleInput();

        verify(player).move(-1);
        verify(player, never()).jump();
    }

    @Test
    void testHandleInput_MoveRightAndJump() {
        when(inputMock.isKeyPressed(Input.Keys.LEFT)).thenReturn(false);
        when(inputMock.isKeyPressed(Input.Keys.RIGHT)).thenReturn(true);
        when(inputMock.isKeyPressed(Input.Keys.UP)).thenReturn(true); // Jump
        when(inputMock.isKeyPressed(Input.Keys.SPACE)).thenReturn(false);

        controller.handleInput();

        verify(player).move(1);
        verify(player).jump();
    }

    @Test
    void testUpdate() {
        float deltaTime = 0.1f;

        controller.update(deltaTime);

        verify(player).update(deltaTime);
    }
}
