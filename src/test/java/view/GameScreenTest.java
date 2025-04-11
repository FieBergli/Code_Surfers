package view;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GameScreenTest {

    @BeforeEach
    void setUp() {
        // not implemented yet
    }

    @Test
    void welcomeScreenTest() {
        // not implemented yet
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

}
