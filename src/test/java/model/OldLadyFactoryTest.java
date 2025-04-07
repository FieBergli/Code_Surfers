package model;

import model.obstacle.OldLady;
import model.obstacle.OldLadyFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import view.GameScreen;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

public class OldLadyFactoryTest {
    private OldLadyFactory oldLadyFactory;

    @BeforeEach
    void setUp() {
        oldLadyFactory = new OldLadyFactory();

        mockStatic(GameScreen.class);
        when(GameScreen.getScreenWidth()).thenReturn(1920F);
        when(GameScreen.getGroundHeight()).thenReturn(100F);
        when(GameScreen.getSuitcaseList()).thenReturn(new ArrayList<>());
        when(GameScreen.getOldLadyList()).thenReturn(new ArrayList<>());
    }

    @Test
    void getOldLadyListSize() {
        List<OldLady> oldLadyList = oldLadyFactory.generateItemsList(10);
        assertEquals(10, oldLadyList.size());
    }

}
