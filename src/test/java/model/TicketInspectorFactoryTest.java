package model;
import model.obstacle.Suitcase;
import model.obstacle.TicketInspector;
import model.obstacle.TicketInspectorFactory;
import model.powerUps.Coin;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import view.GameScreen;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class TicketInspectorFactoryTest {
    private TicketInspectorFactory ticketInspectorFactory;
    private MockedStatic<GameScreen> mockedGameScreen;
    private final float GROUND_HEIGHT = 6.0f;
    private CommonLogic mockCommonLogic;

    @BeforeEach
    void setUp() throws Exception {
        ticketInspectorFactory = new TicketInspectorFactory();
        mockCommonLogic = mock(CommonLogic.class);
        Field commonLogicField = TicketInspectorFactory.class.getDeclaredField("commonLogic");
        commonLogicField.setAccessible(true);
        commonLogicField.set(ticketInspectorFactory, mockCommonLogic);

        when(mockCommonLogic.collision(any(), any())).thenReturn(false);
        when(mockCommonLogic.isInScreen(any())).thenReturn(true);

        mockedGameScreen = mockStatic(GameScreen.class);
        mockedGameScreen.when(GameScreen::getGroundHeight).thenReturn(GROUND_HEIGHT);
        mockedGameScreen.when(GameScreen::getScreenWidth).thenReturn(800.0f);
        mockedGameScreen.when(GameScreen::getSuitcaseList).thenReturn(new ArrayList<>());
        mockedGameScreen.when(GameScreen::getCoinList).thenReturn(new ArrayList<>());
    }

    @AfterEach
    void tearDown() {
        mockedGameScreen.close();
    }

    @Test
    void ticketInspectorPlacedOnGroundHeight() {
        List<TicketInspector> ticketInspectorList = ticketInspectorFactory.generateItemsList(10);
        int ticketInspectorY = (int) GROUND_HEIGHT;
        for (TicketInspector inspector : ticketInspectorList) {
            assertEquals(ticketInspectorY, inspector.getPosition().y());
        }
    }

    @Test
    void ticketInspectorListSize(){
        List<TicketInspector> ticketInspectorList = ticketInspectorFactory.generateItemsList(10);
        assertEquals(10, ticketInspectorList.size());
    }

    @Test
    void ticketInspectorNotPlacedOnSuitcase(){
        List<Suitcase> suitcases = new ArrayList<>();
        suitcases.add(new Suitcase(new Position(100, (int)GROUND_HEIGHT)));

        GameScreen.setSuitcaseList(suitcases);

        List<TicketInspector> ticketInspectorList = ticketInspectorFactory.generateItemsList(10);

        for (TicketInspector ticketInspector : ticketInspectorList) {
            for (Suitcase suitcase : GameScreen.getSuitcaseList()) {
                assertTrue(suitcase.getPosition().x()!= ticketInspector.getPosition().x());
            }
        }
    }

//    @Test
//    void ticketInspectorNotPlacedOnCoin(){
//        List<Coin> coins = new ArrayList<>();
//        coins.add(new Coin(new Position(100, (int)GROUND_HEIGHT)));
//        GameScreen.setCoinList(coins);
//        List<TicketInspector> ticketInspectorList = ticketInspectorFactory.generateItemsList(10);
//        for (TicketInspector ticketInspector : ticketInspectorList) {
//            for (Coin coin : GameScreen.getCoinList()) {
//                assertTrue(coin.getPosition().x()!= ticketInspector.getPosition().x());
//            }
//        }
//    }


}