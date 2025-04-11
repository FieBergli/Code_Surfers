package model;
import model.obstacle.Suitcase;
import model.obstacle.TicketInspector;
import model.obstacle.OldLady;
import model.obstacle.OldLadyFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import view.GameScreen;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class OldLadyFactoryTest {

    OldLadyFactory factory;
    CommonLogic commonLogic;

    @BeforeEach
    void setUp() {
        commonLogic = new CommonLogic();
        factory = new OldLadyFactory();
        GameScreen.setSuitcaseList(new ArrayList<>());
        GameScreen.setTicketInspectorList(new ArrayList<>());
    }

    @Test
    void getOldLadyListSize() {
        int count = 5;
        List<OldLady> oldLadies = factory.generateItemsList(count);
        assertEquals(count, oldLadies.size());
    }

    @Test
    void oldLadyNotPlacedNearSuitcases() {
        List<Suitcase> suitcases = new ArrayList<>();
        suitcases.add(new Suitcase(new Position(850,(int) GameScreen.getGroundHeight())));
        GameScreen.setSuitcaseList(suitcases);

        List<OldLady> oldLadies = factory.generateItemsList(3);
        for (OldLady oldLady : oldLadies) {
            for (Suitcase suitcase : suitcases) {
                int distance = Math.abs(oldLady.getPosition().x() - suitcase.getPosition().x());
                assertTrue(distance >= 300);
                assertFalse(commonLogic.collision(oldLady.getHitBox(), suitcase.getHitBox()));
            }
        }
    }


    @Test
    void oldLadyNotPlacedNearTicketInstructor() {
        List<TicketInspector> inspectors = new ArrayList<>();
        inspectors.add(new TicketInspector(new Position(900, (int)GameScreen.getGroundHeight())));
        GameScreen.setTicketInspectorList(inspectors);

        List<OldLady> oldLadies = factory.generateItemsList(3);
        for (OldLady oldLady : oldLadies) {
            for (TicketInspector ticketInspector : inspectors) {
                int distance = Math.abs(oldLady.getPosition().x() - ticketInspector.getPosition().x());
                assertTrue(distance >= 300);
                assertFalse(commonLogic.collision(oldLady.getHitBox(), ticketInspector.getHitBox()));
            }
        }
    }

    @Test
    void oldLadyPlacedInScreen(){
        List<OldLady> oldLadies = factory.generateItemsList(3);
        for (OldLady oldLady : oldLadies) {
            assertTrue(commonLogic.isInScreen(oldLady.getHitBox()));
        }

        OldLady oldLadyNotInScreen = new OldLady((new Position((int) (GameScreen.getWorldWidth() + 200),(int) GameScreen.getGroundHeight())), 100, 1);
        assertFalse(commonLogic.isInScreen(oldLadyNotInScreen.getHitBox()));
    }
}
