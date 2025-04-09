package model;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import model.obstacle.Suitcase;
import model.powerUps.Coin;
import model.powerUps.CoinFactory;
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

class CoinFactoryTest {
//    private CoinFactory coinFactory;
//    private MockedStatic<GameScreen> mockedGameScreen;
//    private MockedStatic<Gdx> mockedGdx;
//    private final float GROUND_HEIGHT = 6.0f;
//
//    @BeforeEach
//    void setUp() {
//        mockedGdx = mockStatic(Gdx.class);
//        mockedGdx.when(() -> Gdx.files.internal("coin.png")).thenReturn(mock(FileHandle.class));
//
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
//        mockedGdx.close();
//        mockedGameScreen.close();
//    }
//
//    @Test
//    void coinPlacedOnGroundHeight() {
//        List<Coin> coinList = coinFactory.generateItemsList(10);
//        int coinY = (int) GROUND_HEIGHT;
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
}