//package model;
//
//
//import model.obstacle.Suitcase;
//import model.powerUps.Coin;
//import model.powerUps.CoinFactory;
//import org.junit.jupiter.api.AfterEach;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.mockito.MockedStatic;
//import view.GameScreen;
//
//import java.lang.reflect.Field;
//import java.util.ArrayList;
//import java.util.List;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//import static org.junit.jupiter.api.Assertions.assertTrue;
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.Mockito.*;
//
//class CoinFactoryTest {
//    private CoinFactory coinFactory;
//    private MockedStatic<GameScreen> mockedGameScreen;
//    private final float GROUND_HEIGHT = 6.0f;
//    private CommonLogic mockCommonLogic;
//
//    @BeforeEach
//    void setUp() throws Exception {
//        coinFactory = new CoinFactory();
//        mockCommonLogic = mock(CommonLogic.class);
//        Field commonLogicField = CoinFactory.class.getDeclaredField("commonLogic");
//        commonLogicField.setAccessible(true);
//        commonLogicField.set(coinFactory, mockCommonLogic);
//
//        when(mockCommonLogic.collision(any(), any())).thenReturn(false);
//        when(mockCommonLogic.isInScreen(any())).thenReturn(true);
//        mockedGameScreen = mockStatic(GameScreen.class);
//        mockedGameScreen.when(GameScreen::getGroundHeight).thenReturn(GROUND_HEIGHT);
//        mockedGameScreen.when(GameScreen::getScreenWidth).thenReturn(800.0f);
//        mockedGameScreen.when(GameScreen::getCoinList).thenReturn(new ArrayList<>());
//        mockedGameScreen.when(GameScreen::getSuitcaseList).thenReturn(new ArrayList<>());
//
//        coinFactory = new CoinFactory();
//    }
//
//    @AfterEach
//    void tearDown() {
//        mockedGameScreen.close();
//    }
//
//    @Test
//    void coinPlacedOnGroundHeight() {
//        List<Coin> coinList = coinFactory.generateItemsList(10);
//        int coinY = (int) GROUND_HEIGHT + 50;
//        for (Coin coin : coinList) {
//            assertEquals(coinY, coin.getPosition().y());
//        }
//    }
//
//    @Test
//    void coinNotPlacedOnSuitcases(){
//        List<Suitcase> suitcases = new ArrayList<>();
//        suitcases.add(new Suitcase(new Position(100, (int)GROUND_HEIGHT)));
//
//        mockedGameScreen.when(GameScreen::getSuitcaseList).thenReturn(suitcases);
//
//        List<Coin> coinList = coinFactory.generateItemsList(10);
//
//        for (Coin coin: coinList) {
//            for (Suitcase suitcase : suitcases) {
//                int distance = Math.abs(suitcase.getPosition().x() - coin.getPosition().x());
//                assertTrue(distance > 300);
//                assertTrue(suitcase.getPosition().x()!= coin.getPosition().x());
//            }
//        }
//    }
//
//    @Test
//    void getCoinListSize() {
//        List<Coin> coinList = coinFactory.generateItemsList(10);
//        assertEquals(10, coinList.size());
//    }
//}