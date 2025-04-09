package model.powerUps;

import model.Player;
import model.Position;
import model.HitBox;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import view.GameScreen;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

public class JumpingShoesTest {

    private JumpingShoes shoes;
    private Player mockPlayer;

    @BeforeEach
    void setup() {
        // Opprett mock Player
        mockPlayer = mock(Player.class);

        // Sett opp dummy-metoder på Player
        when(mockPlayer.getPosition()).thenReturn(new Position(100, 100)); // Dummy posisjon
        shoes = new JumpingShoes(100); // Initialiser JumpingShoes
    }

    @Test
    void testActivatePowerUpStartsTimer() {
        // Act
        boolean active = shoes.activatePowerUps(mockPlayer);

        assertTrue(shoes.areShoesUsed());
    }

    @Test
    void testActivatePowerUpWhenTimerExpires() throws InterruptedException {
        // Simulate that time has passed
        Thread.sleep(7000);

        boolean active = shoes.activatePowerUps(mockPlayer);

        assertTrue(shoes.areShoesUsed()); // Shoes are still used after timer is done
        assertFalse(active); // activatePowerUps should return false if the timer is done
    }

    @Test
    void testActivatePowerUpDoesNotTriggerIfShoesUsed() {
        shoes.activatePowerUps(mockPlayer);
        boolean active = shoes.activatePowerUps(mockPlayer);

        // Assert: Not activate if already activated
        assertTrue(shoes.areShoesUsed());
        assertTrue(active);
    }

    @Test
    void testProgressForTimer() throws InterruptedException {

        shoes.activatePowerUps(mockPlayer);
        Thread.sleep(3000);

        float progress = shoes.getProgressForTimer();

        // Assert: Progress should be between 0 og 1
        assertTrue(progress < 1.0 && progress > 0.0);
    }

}
