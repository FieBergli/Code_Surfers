package inf112.skeleton.app.model;

import model.obstacle.OldLady;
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

    @Test
    void getHeightTest(){
        OldLady oldLady = new OldLady(new Position(50, 50), 100, 1);
        assertEquals(150, oldLady.getHeight());
    }

    @Test
    void getXPositionTest(){
        int xPosition = 50;
        OldLady oldLady = new OldLady(new Position(xPosition, 100), 100, 1);

        assertEquals(xPosition, oldLady.getPosition().getX());
    }

    @Test
    void getYPositionTest(){
        int yPosition = 50;
        OldLady oldLady = new OldLady(new Position(100, yPosition), 100, 1);

        assertEquals(yPosition, oldLady.getPosition().getY());
    }

    @Test
    void moveForwardTest(){
        OldLady oldLady = new OldLady(new Position(0, 0), 100, 2);
        oldLady.move();

        assertEquals(2, oldLady.getPosition().getX());
    }

    @Test
    void turnAroundTest(){
        OldLady oldLady = new OldLady(new Position(0, 0), 10, 5);
        oldLady.move(); // Beveger seg til x = 5
        oldLady.move(); // Beveger seg til x = 10

        assertEquals(10, oldLady.getPosition().getX());

        oldLady.move(); // Skal snu, og deretter gå tilbake til x = 5

        assertEquals(5, oldLady.getPosition().getX());

        oldLady.move(); // Tilbake til start posisjon x = 0

        assertEquals(0, oldLady.getPosition().getX());
    }
}
