package model.power_ups;

import model.CommonLogic;
import model.HitBox;
import model.Position;
import model.obstacle.Factory;
import model.obstacle.Suitcase;
import view.GameScreen;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;


public class JumpingShoesFactory implements Factory<JumpingShoes> {
    private final Random random;
    private final CommonLogic commonLogic;

    public JumpingShoesFactory(){
        this.random = new Random();
        this.commonLogic = new CommonLogic();
    }

    @Override
    public List<JumpingShoes> generateItemsList(int count) {
        List<JumpingShoes> generateCoinList = new ArrayList<>();

        int lastX = 300;
        int minDistance = 4000;

        for (int i = 0; i < count; i++) {
            int x = lastX + minDistance + random.nextInt(1000);
            int y = (int) GameScreen.getGroundHeight() + 50;
            Position position = new Position(x, y);
            JumpingShoes shoes = new JumpingShoes(position);

            HitBox shoesHitBox = new HitBox(position, (int) shoes.getWidth(), (int) shoes.getHeight());
            boolean isOverlapping = false;

            for (Suitcase suitcase : GameScreen.getSuitcaseList()) {
                if (commonLogic.collision(shoesHitBox, suitcase.getHitBox())) {
                    isOverlapping = true;
                    break;
                }
            }
            if (!isOverlapping) {
                generateCoinList.add(shoes);
                lastX = x;
            }
            else {
                i--;
            }
        }
        return generateCoinList;
    }
}
