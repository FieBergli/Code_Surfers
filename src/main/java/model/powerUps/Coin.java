package model.powerUps;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import model.HitBox;
import model.Position;
import view.GameScreen;

public class Coin implements PowerUpsModel {
    private final Sprite sprite;
    private final Texture coinTexture;
    public static int coinCounter = 0;
    private final HitBox hitBox;
    private final float coinWidth;
    private final float coinHeight;

    public Coin(Position pos) {
        this.coinTexture = new Texture("coin.png");
        this.sprite = new Sprite(coinTexture);
        this.coinWidth = GameScreen.getScreenWidth()/12;  // Set desired size
        this.coinHeight = GameScreen.getScreenHeight()/12;
        float coinGround = GameScreen.getGroundHeight() + 50;
        this.sprite.setSize(coinWidth, coinHeight);
        sprite.setPosition(pos.x(), coinGround);
        this.hitBox = new HitBox(getPosition(), (int) coinWidth, (int) coinHeight);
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
    public void collectCoin() {coinCounter++;}

    /**
     * @return the coinCounter
     */
    public static int getCoinCounter() {
        return coinCounter;
    }

}
