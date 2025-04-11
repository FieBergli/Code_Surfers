package controller;


import com.badlogic.gdx.audio.Sound;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

class GenerateSoundsTest {
    private Sound mockCoinSound;
    private Sound mockLooseLifeSound;
    private Sound mockGameOverSound;
    private GenerateSounds generateSounds;

    @BeforeEach
    void setUp() {
        mockCoinSound = mock(Sound.class);
        mockLooseLifeSound = mock(Sound.class);
        mockGameOverSound = mock(Sound.class);

        generateSounds = new GenerateSounds(mockCoinSound, mockLooseLifeSound, mockGameOverSound);
    }

    @Test
    void testCollectCoinSoundPlaysSound() {
        generateSounds.collectCoinSound();
        verify(mockCoinSound).play();
    }

    @Test
    void testLooseLifeSoundPlaysSound() {
        generateSounds.looseLifeSound();
        verify(mockLooseLifeSound).play();
    }

    @Test
    void testGameOverSoundPlaysSound() {
        generateSounds.gameOverSound();
        verify(mockGameOverSound).play();
    }
}
