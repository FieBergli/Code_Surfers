package view;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GameScreenTest {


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
