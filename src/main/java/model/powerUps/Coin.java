package model.powerUps;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import model.HitBox;
import model.Position;
import view.GameScreen;
import model.Position;

public class Coin implements PowerUpsModel {
    private Sprite sprite;
    private static Texture coinTexture;
    public static int coinCounter = 0;
    private HitBox hitBox;
    private float coinWidth;
    private float coinHeight;

    public Coin(Position pos) {
//        this.coinTexture = new Texture("coin.png");
        if (coinTexture == null) {
            throw new IllegalStateException("Coin texture is not initialized.");
        }
        this.sprite = new Sprite(coinTexture);
        this.coinWidth = GameScreen.getScreenWidth()/12;  // Set desired size
        this.coinHeight = GameScreen.getScreenHeight()/12;
        float coinGround = GameScreen.getGroundHight() + 50;
        this.sprite.setSize(coinWidth, coinHeight);
        sprite.setPosition(pos.x(), coinGround);
        this.hitBox = new HitBox(getPosition(), (int) coinWidth, (int) coinHeight);
    }

    /**
     * Sets a shared coin texture used in coinFactory
     * @param texture
     */
    public static void setCoinTexture(Texture texture) {
        if (coinTexture == null) {
            coinTexture = texture;
        } else {
            throw new IllegalStateException("Coin texture is already initialized.");
        }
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
        return coinHeight ;
    }

    @Override
    public boolean move() {
        return false;
    }

    @Override
    public void dispose() {
        coinTexture.dispose();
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
     * @return the updated coinCounter
     */
    public void collectCoin() {coinCounter++;}

    /**
     * @return the coinCounter
     */
    public static int getCoinCounter() {
        return (coinCounter*10);
    }

}
