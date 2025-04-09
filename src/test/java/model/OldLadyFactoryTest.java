package model;

import model.obstacle.OldLady;
import model.obstacle.OldLadyFactory;
import model.obstacle.Suitcase;
import model.obstacle.TicketInspector;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import view.GameScreen;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

public class OldLadyFactoryTest {
    private OldLadyFactory oldLadyFactory;
    private MockedStatic<GameScreen> mockedGameScreen;
    private final float GROUND_HEIGHT = 6.0f;

    @BeforeEach
    void setUp() {
        oldLadyFactory = new OldLadyFactory();

        mockedGameScreen = mockStatic(GameScreen.class);
        mockedGameScreen.when(GameScreen::getGroundHeight).thenReturn(GROUND_HEIGHT);
        mockedGameScreen.when(GameScreen::getScreenWidth).thenReturn(800.0f);
        mockedGameScreen.when(GameScreen::getSuitcaseList).thenReturn(new ArrayList<>());
        mockedGameScreen.when(GameScreen::getTicketInspectorList).thenReturn(new ArrayList<>());
    }

    @AfterEach
    void tearDown() {
        mockedGameScreen.close();
    }

    @Test
    void oldLadyPlacedOnGroundHeight(){
        List<OldLady> oldLadyList = oldLadyFactory.generateItemsList(10);
        int oldLadyY = (int) GROUND_HEIGHT;
        for (OldLady oldLady : oldLadyList) {
            assertEquals(oldLadyY, oldLady.getPosition().y());
        }
    }


    @Test
    void oldLadyNotPlacedOnSuitcases(){
        List<Suitcase> suitcases = new ArrayList<>();
        suitcases.add(new Suitcase(new Position(100, (int)GROUND_HEIGHT)));

        mockedGameScreen.when(GameScreen::getSuitcaseList).thenReturn(suitcases);

        List<OldLady> oldLadyList = oldLadyFactory.generateItemsList(10);

        for (OldLady oldLady : oldLadyList) {
            for (Suitcase suitcase : suitcases) {
                int distance = Math.abs(suitcase.getPosition().x() - oldLady.getPosition().x());
                assertTrue(distance > 300);
                assertTrue(suitcase.getPosition().x()!= oldLady.getPosition().x());
            }
        }
    }

    @Test
    void oldLadyNotPlacedOnTicketInstructor(){
        List<TicketInspector> ticketInspectors = new ArrayList<>();
        ticketInspectors.add(new TicketInspector(new Position(100, (int)GROUND_HEIGHT)));

        mockedGameScreen.when(GameScreen::getTicketInspectorList).thenReturn(ticketInspectors);

        List<OldLady> oldLadyList = oldLadyFactory.generateItemsList(10);
        for (OldLady oldLady : oldLadyList) {
            for (TicketInspector ticketInspector : ticketInspectors) {
                int distance = Math.abs(ticketInspector.getPosition().x() - oldLady.getPosition().x());
                assertTrue(distance > 300);
                assertTrue(ticketInspector.getPosition().x()!= oldLady.getPosition().x());
            }
        }
    }

    @Test
    void getOldLadyListSize() {
        List<OldLady> oldLadyList = oldLadyFactory.generateItemsList(10);
        assertEquals(10, oldLadyList.size());
    }
}