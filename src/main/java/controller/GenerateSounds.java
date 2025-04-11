package controller;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Sound;

public class GenerateSounds {
    private final Sound coinSound = Gdx.audio.newSound(Gdx.files.internal("coin-257878.mp3"));
    private final Sound looseLifeSound = Gdx.audio.newSound(Gdx.files.internal("falled-sound-effect-278635.mp3"));
    private final Sound gameOverSound = Gdx.audio.newSound(Gdx.files.internal("violin-lose-5-185126.mp3"));

    public void collectCoinSound() {
        coinSound.play();
    }

    public void looseLifeSound() {
        looseLifeSound.play();
    }

    public void gameOverSound() {
        gameOverSound.play();
    }
}
