package model.powerUps;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import model.Position;
import model.obstacle.Factory;
import model.obstacle.Suitcase;
import view.GameScreen;
import model.CommonLogic;
import model.HitBox;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class CoinFactory implements Factory<Coin> {

    private List<Coin> coinList;
    private final Texture coinPicture;

    public CoinFactory(){
        this.coinPicture = new Texture(Gdx.files.internal("coin.png"));
    }

    @Override
    public List<Coin> getItemsList() {
        return coinList;
    }

    /**
     * Coin can not appear where a suitcase is placed
     * @param count is the number of items added in the list
     * @return List<Coin>
     */
    @Override
    public List<Coin> generateItemsList(int count) {
        List<Coin> generateCoinList = new ArrayList<>();
        CommonLogic commonLogic = new CommonLogic();

        int lastX = 600;
        int minDistance = 250;
        Random random = new Random();

        for (int i = 0; i < count; i++) {
            int x = lastX + minDistance + random.nextInt(1000);
            int y = (int) GameScreen.getGroundHight() + 50;
            Position position = new Position(x, y);
            Coin coin = new Coin(position);
            HitBox coinHitBox = new HitBox(position, coin.getWidth(), coin.getHeight());

            boolean isOverlapping = false;

            for (Suitcase suitcase : GameScreen.getSuitcaseList()) {
                if (commonLogic.collision(coinHitBox, suitcase.getHitBox())) {
                    isOverlapping = true;
                    break;
                }
            }
                if (!isOverlapping) {
                    generateCoinList.add(coin);
                    lastX = x;
                }
                else {
                    i--;
                    System.out.println("Advarsel: Fant ikke en gyldig plassering for mynt, prøver på nytt.");
                }
        }
        coinList = generateCoinList;
        return generateCoinList;
    }


    @Override
    public void render(SpriteBatch batch) {
        List<Coin> coinList = GameScreen.getCoinList();
        for (Coin coin : coinList) {
            batch.draw(coinPicture, coin.getPosition().x(), coin.getPosition().y(), coin.getWidth(), coin.getHeight());
        }
    }
}
