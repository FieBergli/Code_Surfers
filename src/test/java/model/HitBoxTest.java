package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;


public class HitBoxTest {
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
    void testNullObject(){
        assertNotEquals(null, hitBox);
    }

    @Test
    void differentClass(){
        String differentClass = "String";
        assertNotEquals(differentClass, hitBox);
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

}
