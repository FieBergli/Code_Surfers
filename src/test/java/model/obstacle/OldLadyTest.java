package model.obstacle;

import model.CommonLogic;
import model.HitBox;
import model.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class OldLadyTest {
    private OldLady oldLady;
    private CommonLogic mockLogic;
    private Position startPosition;

    @BeforeEach
    void setUp() {
        mockLogic = mock(CommonLogic.class);
        startPosition = new Position(100, 200);
        oldLady = new OldLady(startPosition, 200, 10);

        OldLady.commonLogic = mockLogic;
    }

    @Test
    void startPositionTest() {
        assertEquals(oldLady.getPosition(), startPosition);
    }

    @Test
    void getWidthTest() {
        assertEquals(170, oldLady.getWidth());
    }

    @Test
    void getHeightTest(){
        assertEquals(160, oldLady.getHeight());
    }

    @Test
    void getXPositionTest(){
        int xPosition = 50;
        OldLady oldLady1 = new OldLady(new Position(xPosition, 100), 100, 1);

        assertEquals(xPosition, oldLady1.getPosition().x());
    }

    @Test
    void getYPositionTest(){
        int yPosition = 50;
        OldLady oldLady2 = new OldLady(new Position(100, yPosition), 100, 1);

        assertEquals(yPosition, oldLady2.getPosition().y());
    }

    @Test
    void testMove_NormalMovement() {
        when(mockLogic.collisionWithSuitcases(any(HitBox.class))).thenReturn(false);
        when(mockLogic.isInScreen(any(HitBox.class))).thenReturn(true);

        int initialX = oldLady.getPosition().x();
        oldLady.move();
        assertEquals(initialX + 10, oldLady.getPosition().x());
    }

    @Test
    void testMove_ReverseAtMaxDistance() {
        when(mockLogic.collisionWithSuitcases(any(HitBox.class))).thenReturn(false);
        when(mockLogic.isInScreen(any(HitBox.class))).thenReturn(true);

        for (int i = 0; i < 20; i++) {
            oldLady.move();
        }

        int beforeTurnX = oldLady.getPosition().x();
        oldLady.move();
        int afterTurnX = oldLady.getPosition().x();

        assertTrue(afterTurnX < beforeTurnX, "OldLady should turn around at max distance");
    }


    @Test
    void testMove_StopsAtScreenEdge() {
        when(mockLogic.collisionWithSuitcases(any(HitBox.class))).thenReturn(false);
        when(mockLogic.isInScreen(any(HitBox.class))).thenReturn(false);

        int initialX = oldLady.getPosition().x();
        oldLady.move();
        assertEquals(initialX - 10, oldLady.getPosition().x(), "OldLady should turn around at screen edge");
    }

    @Test
    void testGetHitBoxNotNull(){
        assertNotNull(oldLady.getHitBox());
    }

    @Test
    void testGetHitBox(){
        HitBox hitBox = new HitBox(oldLady.getPosition(), (int) (oldLady.getWidth()*0.65), (int) (oldLady.getHeight() * 0.6));
        assertEquals(oldLady.getHitBox(), hitBox);
    }

    @Test
    void testMove_CollisionWithSuitcase() {
        when(mockLogic.collisionWithSuitcases(any(HitBox.class))).thenReturn(true, false);

        int initialX = oldLady.getPosition().x();

        oldLady.move();
        oldLady.move();

        int newX = oldLady.getPosition().x();

        assertEquals(initialX - 10, newX, "OldLady should reverse direction after colliding with suitcase");
    }

    @Test
    void testMove_CollisionWithTicketInstructor() {
        when(mockLogic.collisionWithTicketInspector(any(HitBox.class))).thenReturn(true, false);

        int initialX = oldLady.getPosition().x();

        oldLady.move();
        oldLady.move();

        int newX = oldLady.getPosition().x();

        assertEquals(initialX - 10, newX);
    }

    @Test
    void testEqualsOldLady(){
        OldLady identicOldLady = new OldLady(startPosition, 200, 10);
        assertEquals(oldLady, identicOldLady);
    }

    @Test
    void testNotEqualsOldLady(){
        OldLady differentOldLady = new OldLady(new Position(10,10), 100, 2);
        assertNotEquals(oldLady, differentOldLady);
    }

    @Test
    void testNullObjectOldLady(){
        assertNotEquals( oldLady, null);
    }

    @Test
    void testDifferentPosition(){
        OldLady newOldLady = new OldLady(new Position(10,10), 200, 10);
        assertNotEquals(newOldLady.getPosition(), oldLady.getPosition());
        assertNotEquals(oldLady, newOldLady);
    }

    @Test
    void testDifferentDistance(){
        OldLady newOldLady = new OldLady(startPosition, 100, 10);
        assertNotEquals(oldLady, newOldLady);
    }

    @Test
    void testDifferentSpeed(){
        OldLady newOldLady = new OldLady(startPosition, 200, 2);
        assertNotEquals(oldLady, newOldLady);
    }

    @Test
    void testEquals_DifferentClass() {
        String differentClassObject = "I am not an OldLady";
        assertNotEquals(oldLady, differentClassObject);
    }

    @Test
    void sameOldLadyObject(){
        assertEquals(oldLady, oldLady);
    }

    @Test
    void testHashCode() {
        OldLady oldLady3 = new OldLady(startPosition, 200, 10);
        OldLady identicOldLady = new OldLady(startPosition, 200, 10);
        assertEquals(oldLady3.hashCode(), identicOldLady.hashCode());

        OldLady newOldLady = new OldLady(startPosition, 100, 5);
        OldLady identicNewOldLady = new OldLady(startPosition, 100, 5);
        assertEquals(newOldLady.hashCode(), identicNewOldLady.hashCode());

        OldLady oldLady2 = new OldLady(null, 200, 10);
        int hashCode = oldLady2.hashCode();
        assertNotNull(hashCode, "HashCode should not be null even when position is null");
    }
}
