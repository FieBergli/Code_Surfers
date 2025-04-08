package model;

import model.obstacle.TicketInspector;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TicketInspectorTest {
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
    }

    @Test
    void getWidth() {
        assertEquals(150, ticketInspector.getWidth());
    }

    @Test
    void getHeight() {
        assertEquals(150, ticketInspector.getHeight());
    }

    @Test
    void getHitBox(){
        HitBox hitBox = new HitBox(position, ticketInspector.getWidth(),ticketInspector.getHeight());
        assertEquals(hitBox, ticketInspector.getHitBox());
    }
}

