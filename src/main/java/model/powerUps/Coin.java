package model.powerUps;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import model.HitBox;
import model.Position;
import view.GameScreen;

public class Coin implements PowerUpsModel {
    private final Position position;
    public static int coinCounter = 0;
    private final HitBox hitBox;
    private final float coinWidth = GameScreen.getScreenWidth() / 12;
    private final float coinHeight = GameScreen.getScreenHeight() / 12;
    private final Sound coinSound = Gdx.audio.newSound(Gdx.files.internal("coin-257878.mp3"));

    public Coin(Position position) {
        this.position = position;
        this.hitBox = new HitBox(getPosition(), (int) coinWidth, (int) coinHeight);
    }

    /**
     * resets coin counter for a new game
     */
    public static void resetCoinCounter() {
        coinCounter = 0;
    }


    @Override
    public Position getPosition() {
        return position;
    }

    @Override
    public float getWidth() {
        return coinWidth;
    }

    @Override
    public float getHeight() {
        return coinHeight ;
    }

    @Override
    public boolean move() {
        return false;
    }


    @Override
    public HitBox getHitBox() {
        return hitBox;
    }

    /**
     * Updates the coinCounter
     */
    public void collectCoin() {coinCounter++;
        coinSound.play();
    }

    /**
     * @return the coinCounter
     */
    public static int getCoinCounter() {
        return (coinCounter*10);
    }

    /**
     * updates coinCounter when paying for a ticket
     * @return true if enough money, false if not
     */
    public static boolean payTicket() {
        coinCounter -= 1;
        if (coinCounter < 0) {
            resetCoinCounter();
            return false;
        }
        return true;
    }
}
