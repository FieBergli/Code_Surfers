package model.power_ups;

import model.Player;
import model.Position;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class JumpingShoesTest {

    private JumpingShoes shoes;
    private Player mockPlayer;

    @BeforeEach
    void setup() {

        mockPlayer = mock(Player.class);

        when(mockPlayer.getPosition()).thenReturn(new Position(100, 100));
        shoes = new JumpingShoes(new Position(100, 100));
    }

    @Test
    void testActivatePowerUpStartsTimer() {
        boolean active = shoes.activatePowerUps(mockPlayer);
        assertTrue(shoes.areShoesUsed());
    }

    @Test
    void testActivatePowerUpWhenTimerExpires() throws InterruptedException {
        Thread.sleep(7000);

        boolean active = shoes.activatePowerUps(mockPlayer);

        assertTrue(shoes.areShoesUsed());
        assertFalse(active);
    }

    @Test
    void testActivatePowerUpDoesNotTriggerIfShoesUsed() {
        shoes.activatePowerUps(mockPlayer);
        boolean active = shoes.activatePowerUps(mockPlayer);

        assertTrue(shoes.areShoesUsed());
        assertTrue(active);
    }

    @Test
    void testProgressForTimer() throws InterruptedException {

        shoes.activatePowerUps(mockPlayer);
        Thread.sleep(3000);

        float progress = shoes.getProgressForTimer();

        assertTrue(progress < 1.0 && progress > 0.0);
    }

}
