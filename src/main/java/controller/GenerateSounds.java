package controller;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Sound;

public class GenerateSounds {
    private final Sound coinSound;
    private final Sound looseLifeSound;
    private final Sound gameOverSound;
    private final Sound winSound;

    public GenerateSounds() {
        coinSound = Gdx.audio.newSound(Gdx.files.internal("Sounds/coin-257878.mp3"));
        looseLifeSound = Gdx.audio.newSound(Gdx.files.internal("Sounds/falled-sound-effect-278635.mp3"));
        gameOverSound = Gdx.audio.newSound(Gdx.files.internal("Sounds/violin-lose-5-185126.mp3"));
        winSound = Gdx.audio.newSound(Gdx.files.internal("Sounds/success-1-6297.mp3"));
    }

    public GenerateSounds(Sound coinSound, Sound looseLifeSound, Sound gameOverSound, Sound winSound) {
        this.coinSound = coinSound;
        this.looseLifeSound = looseLifeSound;
        this.gameOverSound = gameOverSound;
        this.winSound = winSound;
    }

    /**
     * Plays the sound effect associated with collecting a coin
     */
    public void collectCoinSound() {
        coinSound.play();
    }

    /**
     * Playes the sound effect triggered when the player loses a life
    */
    public void looseLifeSound() {
        looseLifeSound.play();
    }

    /**
     * Plays the sound effect for GAMEOVER
     */
    public void gameOverSound() {
        gameOverSound.play();
    }

    public void winSound(){winSound.play();}


}
