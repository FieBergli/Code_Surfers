package model.power_ups;

import model.CommonLogic;
import model.Position;
import model.obstacle.Suitcase;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;
import view.GameScreen;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class JumpingShoesFactoryTest {

    private JumpingShoesFactory factory;
    private MockedStatic<GameScreen> mockedGameScreen;
    private CommonLogic mockCommonLogic;
    private static final float GROUND_HEIGHT = 6.0f;

    @BeforeEach
    void setUp() throws Exception {
        factory = new JumpingShoesFactory();
        mockCommonLogic = mock(CommonLogic.class);

        // Erstatt CommonLogic med mock
        Field field = JumpingShoesFactory.class.getDeclaredField("commonLogic");
        field.setAccessible(true);
        field.set(factory, mockCommonLogic);

        when(mockCommonLogic.collision(any(), any())).thenReturn(false);

        mockedGameScreen = mockStatic(GameScreen.class);
        mockedGameScreen.when(GameScreen::getGroundHeight).thenReturn(GROUND_HEIGHT);
    }

    @AfterEach
    void tearDown() {
        mockedGameScreen.close();
    }

    @Test
    void shoesArePlacedOnCorrectHeight() {
        List<JumpingShoes> list = factory.generateItemsList(10);
        int expectedY = (int) GROUND_HEIGHT + 50;

        for (JumpingShoes shoes : list) {
            assertEquals(expectedY, shoes.getPosition().y(), "JumpingShoes should be placed at ground height + 50");
        }
    }

    @Test
    void shoesAreNotPlacedOnSuitcases() {
        List<Suitcase> suitcases = new ArrayList<>();
        suitcases.add(new Suitcase(new Position(100, (int) GROUND_HEIGHT)));
        mockedGameScreen.when(GameScreen::getSuitcaseList).thenReturn(suitcases);

        // Simuler at kollisjoner aldri skjer
        when(mockCommonLogic.collision(any(), any())).thenReturn(false);

        List<JumpingShoes> list = factory.generateItemsList(10);
        assertEquals(10, list.size(), "Should generate 10 JumpingShoes");

        for (JumpingShoes shoes : list) {
            for (Suitcase suitcase : suitcases) {
                int dx = Math.abs(shoes.getPosition().x() - suitcase.getPosition().x());
                assertTrue(dx > 300, "Shoes should not be too close to suitcase");
            }
        }
    }

    @Test
    void generatesCorrectAmount() {
        List<JumpingShoes> list = factory.generateItemsList(5);
        assertEquals(5, list.size(), "Should generate exactly 5 JumpingShoes");
    }
}
