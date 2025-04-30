package model.obstacle;

import model.HitBox;
import model.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class TicketInspectorTest {
    private TicketInspector ticketInspector;
    private Position position;

    @BeforeEach
    void setUp() {
        position = new Position(20, 20);
        ticketInspector = new TicketInspector(position);
    }

    @Test
    void getPosition() {
        assertEquals(position, ticketInspector.getPosition());
        assertEquals(20, ticketInspector.getPosition().y());
        assertEquals(20, ticketInspector.getPosition().x());
    }

    @Test
    void getWidth() {
        assertEquals(150, ticketInspector.getWidth());
    }

    @Test
    void getHeight() {
        assertEquals(250, ticketInspector.getHeight());
    }

    @Test
    void getHitBox(){
        HitBox hitBox = new HitBox(position, ticketInspector.getWidth(),ticketInspector.getHeight());
        assertEquals(hitBox, ticketInspector.getHitBox());
    }
}

