package inf112.skeleton.app.model;

import model.OldLady;
import model.Position;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class OldLadyTest {

    @Test
    void startPositionTest() {
        Position startPosition = new Position(50, 50);
        OldLady oldLady = new OldLady(startPosition, 100, 1);

        assertEquals(oldLady.getPosition(), startPosition);
    }

    @Test
    void getWidthTest() {
        OldLady oldLady = new OldLady(new Position(50, 50), 100, 1);
        assertEquals(150, oldLady.getWidth());
    }
}
