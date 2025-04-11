package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


class HitBoxTest {
    private HitBox hitBox;
    private Position position;
    private int width;
    private int height;

    @BeforeEach
    void setUp() {
        position = new Position(0, 0);
        width = 10;
        height = 20;
        hitBox = new HitBox(position, width, height);
    }

    @Test
    void leftBoundary(){
        int left = 0;
        assertEquals(left, hitBox.leftBoundary());
    }

    @Test
    void rightBoundary(){
        int right = position.x() + width;
        assertEquals(right, hitBox.rightBoundary());
    }

    @Test
    void topBoundary(){
        int top = position.y() + height;
        assertEquals(top, hitBox.topBoundary());
    }

    @Test
    void bottomBoundary(){
        int bottom = position.y();
        assertEquals(bottom, hitBox.bottomBoundary());
    }

    @Test
    void moveHitBox(){
        Position newPosition = new Position(10,10);
        HitBox newHitBox = new HitBox(newPosition, width, height);
        hitBox = hitBox.moveHitBox(newPosition);

        assertEquals(newHitBox, hitBox);
    }


    @Test
    void testEquals(){
        HitBox identicHitBox = new HitBox(position, width, height);
        assertEquals(identicHitBox, hitBox);
    }

    @Test
    void testNotEquals(){
        HitBox differentHitBox = new HitBox(new Position(10,10), width + 100, height + 100);
        assertNotEquals(differentHitBox, hitBox);
    }

    @Test
    void differentClass(){
        String differentClass = "String";
        assertNotEquals(hitBox, differentClass);
    }

    @Test
    void differentWidth(){
        HitBox differentWidthHitBox = new HitBox(position, width + 100, height);
        assertNotEquals(differentWidthHitBox, hitBox);
    }

    @Test
    void differentHeight(){
        HitBox differentHeightHitBox = new HitBox(position, width, height + 100);
        assertNotEquals(differentHeightHitBox, hitBox);
    }

    @Test
    void sameHitBox(){
        assertEquals(hitBox, hitBox);
    }

    @Test
    void hashCodeTest() {
        HitBox hitBox1 = new HitBox(new Position(10, 10), 100, 5);
        HitBox hitBox2 = new HitBox(new Position(10, 10), 100, 5);
        assertEquals(hitBox1.hashCode(), hitBox2.hashCode());

        HitBox hitBox3 = new HitBox(new Position(5, 5), 200, 10);
        HitBox hitBox4 = new HitBox(new Position(5, 5), 100, 5);
        assertNotEquals(hitBox3.hashCode(), hitBox4.hashCode());

        HitBox hitBox5 = new HitBox(null, 100, 5);
        int hashCode = hitBox5.hashCode();
        assertNotNull(hashCode, "HashCode should not be null even though position is null");
    }

    @Test
    void testNullObject(){
        assertNotEquals(null, hitBox);
    }
}
