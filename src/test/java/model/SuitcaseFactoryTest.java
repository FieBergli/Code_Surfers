package model;

import model.obstacle.Suitcase;
import model.obstacle.SuitcaseFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import view.GameScreen;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class SuitcaseFactoryTest {

    SuitcaseFactory factory;

    @BeforeEach
    void init() {
        factory = new SuitcaseFactory();
    }

    @Test
    void createsCorrectAmount() {
        try (MockedStatic<GameScreen> mock = mockStatic(GameScreen.class)) {
            mock.when(GameScreen::getGroundHeight).thenReturn(100f);

            List<Suitcase> list = factory.generateItemsList(4);
            assertEquals(4, list.size());
        }
    }

    @Test
    void usesGroundHeight() {
        try (MockedStatic<GameScreen> mock = mockStatic(GameScreen.class)) {
            mock.when(GameScreen::getGroundHeight).thenReturn(150f);

            List<Suitcase> list = factory.generateItemsList(2);
            for (Suitcase s : list) {
                assertEquals(150, s.getPosition().y());
            }
        }
    }

    @Test
    void xIncreasesMinDistance() {
        try (MockedStatic<GameScreen> mock = mockStatic(GameScreen.class)) {
            mock.when(GameScreen::getGroundHeight).thenReturn(80f);

            List<Suitcase> list = factory.generateItemsList(3);
            int prevX = 800;
            for (Suitcase s : list) {
                assertTrue(s.getPosition().x() >= prevX + 300);
                prevX = s.getPosition().x();
            }
        }
    }

    @Test
    void zeroItemsReturnsEmpty() {
        try (MockedStatic<GameScreen> mock = mockStatic(GameScreen.class)) {
            mock.when(GameScreen::getGroundHeight).thenReturn(120f);

            List<Suitcase> list = factory.generateItemsList(0);
            assertTrue(list.isEmpty());
        }
    }
}
