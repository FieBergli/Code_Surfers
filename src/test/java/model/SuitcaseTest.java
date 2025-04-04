package model;

import model.obstacle.Suitcase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


public class SuitcaseTest {

    private Suitcase suitcase;
    private Position position;

    @BeforeEach
    void setUp() {
        position = new Position(100, 200);
        suitcase = new Suitcase(position);
    }

    @Test
    void testGetPosition() {
        assertEquals(position, suitcase.getPosition(), "Position should match the one given in constructor");
    }

    @Test
    void testGetWidth() {
        assertEquals(80, suitcase.getWidth(), "Width should match the one given in constructor");
    }

    @Test
    void testGetHeight() {
        assertEquals(130, suitcase.getHeight(), "Height should match the one given in constructor");
    }

    @Test
    void testGetHitboxNotNull() {
        assertNotNull(suitcase.getHitBox(), "Hitbox shouldn't be null");
    }

    @Test
    void testMoveDoesNothing() {
        Position beforeMove = suitcase.getPosition();
        suitcase.move();
        Position afterMove = suitcase.getPosition();

        assertEquals(beforeMove, afterMove, "Suitcase should not move");
    }

    @Test
    void testGetHitboxCorrectSizeAndPosition() {
        HitBox expectedHitbox = new HitBox(position, (int)(80 * 0.85), (int)(130 * 0.7));
        assertEquals(expectedHitbox, suitcase.getHitBox(), "Hitbox should match");
    }
}
