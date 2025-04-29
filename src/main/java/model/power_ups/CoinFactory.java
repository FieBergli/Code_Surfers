package model.power_ups;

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
    private final Random random;
    private final CommonLogic commonLogic;

    public CoinFactory(){
        random = new Random();
        commonLogic = new CommonLogic();
    }

    /**
     * Coin can not appear where a suitcase is placed
     * @param count is the number of items added in the list
     * @return List<Coin>
     */
    @Override
    public List<Coin> generateItemsList(int count) {
        List<Coin> generateCoinList = new ArrayList<>();

        int lastX = 300;
        int minDistance = 200;

        for (int i = 0; i < count; i++) {
            int x = lastX + minDistance + random.nextInt(1000);
            // y is either the ground height or the roof height, randomly chosen:
            int y = random.nextBoolean() ? ((int) GameScreen.getGroundHeight() + 50) : (GameScreen.getRoofHeight() + 60);
            Position position = new Position(x, y);
            Coin coin = new Coin(position);

            HitBox coinHitBox = new HitBox(position, (int) coin.getWidth(), (int) coin.getHeight());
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
                }
        }
        return generateCoinList;
    }
}
