package model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GameStateTest {

    @Test
    void gameStateValuesShouldContainAllStates() {
        GameState[] values = GameState.values();
        assertEquals(4, values.length);
        assertArrayEquals(
                new GameState[]{
                        GameState.WELCOME_SCREEN,
                        GameState.ACTIVE_GAME,
                        GameState.GAME_OVER,
                        GameState.YOU_WIN
                },
                values
        );
    }

    @Test
    void valueOfShouldReturnCorrectEnum() {
        assertEquals(GameState.WELCOME_SCREEN, GameState.valueOf("WELCOME_SCREEN"));
        assertEquals(GameState.ACTIVE_GAME, GameState.valueOf("ACTIVE_GAME"));
        assertEquals(GameState.GAME_OVER, GameState.valueOf("GAME_OVER"));
        assertEquals(GameState.YOU_WIN, GameState.valueOf("YOU_WIN"));
    }

    @Test
    void valueOfShouldThrowExceptionOnInvalidValue() {
        assertThrows(IllegalArgumentException.class, () -> GameState.valueOf("INVALID_STATE"));
    }
}
