package model.powerUps;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import model.Position;
import model.obstacle.Suitcase;
import view.GameScreen;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class CoinFactory implements model.obstacle.Factory<Coin> {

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
        List<Suitcase> suitcaseList = GameScreen.getSuitcaseList();

        int lastX = 800;
        int minDistance = 300;
        Random random = new Random();

        for (int i = 0; i < count; i++) {
            int x;
            boolean isOverlapping;
            do {
                x = lastX + minDistance + random.nextInt(1000);
                isOverlapping = false;

                for (Suitcase suitcase : suitcaseList) {
                    int suitcaseX = suitcase.getPosition().x();
                    int suitcaseWidth = suitcase.getWidth();

                    if (x >= suitcaseX && x <= suitcaseX + suitcaseWidth) {
                        isOverlapping = true;
                        break;
                    }
                }
            } while (isOverlapping);

            int y = (int) GameScreen.getGroundHight();
            generateCoinList.add(new Coin(new Position(x, y)));
            lastX = x;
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
