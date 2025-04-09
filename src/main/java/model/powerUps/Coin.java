package model.powerUps;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import model.HitBox;
import model.Position;
import view.GameScreen;

public class Coin implements PowerUpsModel {
    private final Sprite sprite;
    private static Texture coinTexture;
    public static int coinCounter = 0;
    private final HitBox hitBox;
    private final float coinWidth;
    private final float coinHeight;
    private final Sound coinSound = Gdx.audio.newSound(Gdx.files.internal("coin-257878.mp3"));

    public Coin(Position pos) {
        coinTexture = new Texture("coin.png");
        if (coinTexture == null) {
            throw new IllegalStateException("Coin texture is not initialized.");
        }
        this.sprite = new Sprite(coinTexture);
        this.coinWidth = GameScreen.getScreenWidth() / 12; // Set desired size
        this.coinHeight = GameScreen.getScreenHeight() / 12;
        float coinGround = GameScreen.getGroundHeight() + 50;
        this.sprite.setSize(coinWidth, coinHeight);
        sprite.setPosition(pos.x(), coinGround);
        this.hitBox = new HitBox(getPosition(), (int) coinWidth, (int) coinHeight);
    }

    /**
     * Sets a shared coin texture used in coinFactory
     * 
     * @param texture of the coin
     */
    public static void setCoinTexture(Texture texture) {
        if (coinTexture == null) {
            coinTexture = texture;
        } else {
            throw new IllegalStateException("Coin texture is already initialized.");
        }
    }

    /**
     * resets coin counter for a new game
     */
    public static void resetCoinCounter() {
        coinCounter = 0;
    }

    @Override
    public Position getPosition() {
        return new Position((int) sprite.getX(), (int) sprite.getY());
    }

    @Override
    public float getWidth() {
        return coinWidth;
    }

    @Override
    public float getHeight() {
        return coinHeight;
    }

    @Override
    public boolean move() {
        return false;
    }
    
    /**
     * @return the texture of the coin
     */
    public Texture getTexture() {
        return coinTexture;
    }

    @Override
    public HitBox getHitBox() {
        return hitBox;
    }

    /**
     * Updates the coinCounter
     */
    public void collectCoin() {
        System.out.println(coinCounter);
        coinSound.play(10);
        coinCounter++;
    }

    /**
     * @return the coinCounter
     */
    public static int getCoinCounter() {
        return (coinCounter * 10);
    }

    /**
     * updates coinCounter when paying for a ticket
     * 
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
