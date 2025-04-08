package model;
import model.obstacle.Suitcase;
import model.obstacle.TicketInspector;
import model.obstacle.TicketInspectorFactory;
import model.power_ups.Coin;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import view.GameScreen;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class TicketInspectorFactoryTest {

    private TicketInspectorFactory ticketInspectorFactory;
    private List<TicketInspector> ticketInspectorList;


    @BeforeEach
    void setUp() {
        Suitcase suitcase1 = new Suitcase(new Position(10, (int) GameScreen.getScreenHeight()));
        Suitcase suitcase2 = new Suitcase(new Position(100, (int) GameScreen.getScreenHeight()));
        List<Suitcase> suitcaseList = List.of(suitcase1, suitcase2);

        Coin coin1 = new Coin(new Position(150, (int) GameScreen.getScreenHeight()));
        Coin coin2 = new Coin(new Position(250, (int) GameScreen.getScreenHeight()));
        List<Coin> coinList = List.of(coin1, coin2);

        mockStatic(GameScreen.class);
        when(GameScreen.getScreenWidth()).thenReturn(1920F);
        when(GameScreen.getGroundHeight()).thenReturn(100F);
        when(GameScreen.getSuitcaseList()).thenReturn(suitcaseList);
        when(GameScreen.getCoinList()).thenReturn(coinList);

        ticketInspectorFactory = new TicketInspectorFactory();
        ticketInspectorList = ticketInspectorFactory.generateItemsList(10);
    }

//    @Test
//    void ticketInspectorListSize() {
//        assertEquals(10, ticketInspectorList.size());
//    }
//
//    @Test
//    void ticketInspectorY(){
//        int y = (int) GameScreen.getGroundHeight();
//        for (TicketInspector ticketInspector : ticketInspectorList) {
//            assertEquals(y, ticketInspector.getPosition().y());
//        }
//    }


}
