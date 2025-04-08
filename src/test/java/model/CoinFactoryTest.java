package model;

import com.badlogic.gdx.graphics.Texture;
import model.power_ups.Coin;
import model.power_ups.CoinFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import view.GameScreen;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CoinFactoryTest {
//    private CoinFactory coinFactory;
//
//    @Mock
//    private Texture mockTexture;
//
//    @BeforeEach
//    void setUp() {
//        // Mock teksturen som skal brukes i CoinFactory
//        mockTexture = mock(Texture.class);
//
//        // Sett den delte teksten i CoinFactory
//        Coin.setCoinTexture(mockTexture);
//
//        // Opprett CoinFactory-instans
//        coinFactory = new CoinFactory();
//    }
//
//    @Test
//    void testGenerateItemsList() {
//        // Sett opp mock for GameScreen.getGroundHeight() og andre nødvendige metoder
//        when(GameScreen.getGroundHeight()).thenReturn(100F);
//        when(GameScreen.getCoinList()).thenReturn(new ArrayList<>());
//
//        // Generer en liste med mynter
//        List<Coin> coinList = coinFactory.generateItemsList(5);
//
//        // Sjekk at det er 5 mynter
//        assertEquals(5, coinList.size(), "Antallet mynter bør være 5.");
//
//        // Bekreft at hver mynt er laget med den riktige teksten
//        assertTrue(coinList.stream().allMatch(coin -> coin.getTexture() == mockTexture), "Alle mynter skal bruke riktig tekstur.");
//    }

    // Flere tester kan legges til her for ulike scenarioer.
}