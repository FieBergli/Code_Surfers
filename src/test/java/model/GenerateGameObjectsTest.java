package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import view.GameScreen;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class GenerateGameObjectsTest {

    private GenerateGameObjects generator;

    @BeforeEach
    void setup() {
        generator = new GenerateGameObjects();

        GameScreen.setSuitcaseList(new ArrayList<>());
        GameScreen.setCoinList(new ArrayList<>());
        GameScreen.setJumpingShoesList(new ArrayList<>());
        GameScreen.setTicketInspectorList(new ArrayList<>());
        GameScreen.setOldLadyList(new ArrayList<>());
    }

    @Test
    void correctNumberOfObjects(){
        generator.initiateGameObjects();

        assertEquals(20, GameScreen.getSuitcaseList().size(), "Suitcase count should be 20");
        assertEquals(20, GameScreen.getCoinList().size(), "Coin count should be 20");
        assertEquals(2, GameScreen.getJumpingShoesList().size(), "JumpingShoes count should be 2");
        assertTrue(GameScreen.getTicketInspectorList().size() <= 10);
        assertTrue(GameScreen.getOldLadyList().size() <= 10);
    }

    @Test
    void testGroundHeightIsResetProperly(){
        float groundHeight = GameScreen.getGroundHeight();
        generator.initiateGameObjects();
        float groundHeightAfter = GameScreen.getGroundHeight();
        assertEquals(groundHeight, groundHeightAfter, "Ground height should be the same");
    }

    @Test
    void initiateGameObjects(){
        generator.initiateGameObjects();

        assertNotNull(GameScreen.getSuitcaseList(), "Suitcase list should not be null");
        assertNotNull(GameScreen.getCoinList(), "Coin list should not be null");
        assertNotNull(GameScreen.getTicketInspectorList(), "TicketInspector list should not be null");
        assertNotNull(GameScreen.getOldLadyList(), "OldLady list should not be null");
        assertNotNull(GameScreen.getJumpingShoesList(), "JumpingShoes list should not be null");
    }

}
