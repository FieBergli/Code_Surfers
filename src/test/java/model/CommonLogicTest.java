package model;

import model.obstacle.OldLady;
import model.obstacle.Suitcase;
import model.obstacle.TicketInspector;
import model.power_ups.Coin;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import view.GameScreen;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class CommonLogicTest {
    private HitBox hitBox;
    private CommonLogic commonLogic;
    private int width;
    private int height;

    @BeforeEach
    void setUp() {
        width = 10;
        height = 10;
        hitBox = new HitBox(new Position(20,20), width,height);
        commonLogic = new CommonLogic();
    }

    @Test
    void collidesLeft(){
        HitBox newHitBox = new HitBox(new Position(10,20), width,height);
        assertTrue(commonLogic.collision(hitBox, newHitBox));
        newHitBox = new HitBox(new Position(9,20), width,height);
        assertFalse(commonLogic.collision(hitBox, newHitBox));
    }

    @Test
    void collidesRight(){
        HitBox newHitBox = new HitBox(new Position(30,20), width,height);
        assertTrue(commonLogic.collision(hitBox, newHitBox));
        newHitBox = new HitBox(new Position(31,20), width,height);
        assertFalse(commonLogic.collision(hitBox, newHitBox));
    }

    @Test
    void collidesTop(){
        HitBox newHitBox = new HitBox(new Position(20,30), width,height);
        assertTrue(commonLogic.collision(hitBox, newHitBox));
        newHitBox = new HitBox(new Position(20,31), width,height);
        assertFalse(commonLogic.collision(hitBox, newHitBox));
    }

    @Test
    void collidesBottom(){
        HitBox newHitBox = new HitBox(new Position(20,10), width,height);
        assertTrue(commonLogic.collision(hitBox, newHitBox));
        newHitBox = new HitBox(new Position(10,9), width,height);
        assertFalse(commonLogic.collision(hitBox, newHitBox));
    }

    @Test
    void testInScreen(){
        assertTrue(commonLogic.isInScreen(hitBox));

        HitBox xOver = new HitBox(new Position((int)GameScreen.getWorldWidth() + 1,0), width,height);
        assertFalse(commonLogic.isInScreen(xOver));

        HitBox yOver = new HitBox(new Position(0,(int) GameScreen.getScreenHeight() + 1), width,height);
        assertFalse(commonLogic.isInScreen(yOver));

        HitBox xUnder = new HitBox((new Position(-1, 0)), width,height );
        assertFalse(commonLogic.isInScreen(xUnder));

        HitBox yUnder = new HitBox((new Position(0, -1)), width,height );
        assertFalse(commonLogic.isInScreen(yUnder));
    }

    @Test
    void isOnGround(){
        int groundHeight = (int) GameScreen.getGroundHeight();
        HitBox newHitBox = new HitBox(new Position(0, groundHeight), width, height);
        assertTrue(commonLogic.isOnGround(newHitBox));
        newHitBox = new HitBox(new Position(0, groundHeight+1), width, height);
        assertFalse(commonLogic.isOnGround(newHitBox));
    }

    @Test
    void collisionWithSuitcases(){
        Suitcase suitcase1 = mock(Suitcase.class);
        Suitcase suitcase2 = mock(Suitcase.class);

        HitBox suitcase1HitBox = new HitBox(new Position(0,0), width,height);
        HitBox suitcase2HitBox = new HitBox(new Position(10,20), width,height);

        when(suitcase1.getHitBox()).thenReturn(suitcase1HitBox);
        when(suitcase2.getHitBox()).thenReturn(suitcase2HitBox);

        List<Suitcase> suitcaseList = new ArrayList<>();
        suitcaseList.add(suitcase1);
        GameScreen.setSuitcaseList(suitcaseList);

        assertFalse(commonLogic.collisionWithSuitcases(hitBox));

        suitcaseList.add(suitcase2);
        GameScreen.setSuitcaseList(suitcaseList);

        assertTrue(commonLogic.collisionWithSuitcases(hitBox));
    }

    @Test
    void collisionWithTicketInspector(){
        TicketInspector ticketInspector1 = mock(TicketInspector.class);
        TicketInspector ticketInspector2 = mock(TicketInspector.class);

        HitBox ticketInspectorHitBox1 = new HitBox(new Position(0,0), width,height);
        HitBox ticketInspectorHitBox2 = new HitBox(new Position(10,20), width,height);

        when(ticketInspector1.getHitBox()).thenReturn(ticketInspectorHitBox1);
        when(ticketInspector2.getHitBox()).thenReturn(ticketInspectorHitBox2);

        List<TicketInspector> ticketInspectorList = new ArrayList<>();
        ticketInspectorList.add(ticketInspector1);
        GameScreen.setTicketInspectorList(ticketInspectorList);

        assertFalse(commonLogic.collisionWithTicketInspector(hitBox));
        ticketInspectorList.add(ticketInspector2);
        GameScreen.setTicketInspectorList(ticketInspectorList);

        assertTrue(commonLogic.collisionWithTicketInspector(hitBox));

    }

    @Test
    void collisionWithCoin() {
        Coin coin1 = mock(Coin.class);
        Coin coin2 = mock(Coin.class);

        HitBox coin1HitBox = new HitBox(new Position(0,0), width, height);
        HitBox coin2HitBox = new HitBox(new Position(10, 20), width, height);

        when(coin1.getHitBox()).thenReturn(coin1HitBox);
        when(coin2.getHitBox()).thenReturn(coin2HitBox);

        List<Coin> coinList = new ArrayList<>();
        coinList.add(coin1);
        GameScreen.setCoinList(coinList);

        assertFalse(commonLogic.collisionWithCoin(hitBox));

        coinList.add(coin2);
        GameScreen.setCoinList(coinList);

        assertTrue(commonLogic.collisionWithCoin(hitBox));

        assertFalse(GameScreen.getCoinList().contains(coin2));

        assertTrue(GameScreen.getCoinList().contains(coin1));
    }

    @Test
    void collisionWithOldLadies(){
        OldLady oldLady1 = mock(OldLady.class);
        OldLady oldLady2 = mock(OldLady.class);

        HitBox oldLadyHitBox1 = new HitBox(new Position(0,0), width, height);
        HitBox oldLadyHitBox2 = new HitBox(new Position(10,20), width, height);

        when(oldLady1.getHitBox()).thenReturn(oldLadyHitBox1);
        when(oldLady2.getHitBox()).thenReturn(oldLadyHitBox2);

        List<OldLady> oldLadyList = new ArrayList<>();
        oldLadyList.add(oldLady1);

        GameScreen.setOldLadyList(oldLadyList);

        assertFalse(commonLogic.collisionWithOldLadies(hitBox));
        oldLadyList.add(oldLady2);
        GameScreen.setOldLadyList(oldLadyList);

        assertTrue(commonLogic.collisionWithOldLadies(hitBox));
    }




}
