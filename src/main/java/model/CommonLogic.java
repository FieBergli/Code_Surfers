package model;

import model.obstacle.OldLady;
import model.obstacle.Suitcase;
import model.obstacle.TicketInspector;
import model.powerUps.Coin;
import model.powerUps.JumpingShoes;
import view.GameScreen;

public class CommonLogic implements ICommonLogic{

    @Override
    public boolean collisionWithSuitcases(HitBox hitBox) {

        for (Suitcase suitcase : GameScreen.getSuitcaseList()){
            if (collision(suitcase.getHitBox(), hitBox)){
                return true;
            }
        }
        return false;
    }
    @Override
    public boolean collisionWithTicketInspector(HitBox hitBox) {
        for (TicketInspector ticketInspector : GameScreen.getTicketInspectorList()){
            if (collision(ticketInspector.getHitBox(), hitBox)){
                return true;
            }
        }
        return false;
    }

    /**
     * Checks if a hitBox collides with the coins
     * Coin gets removed when hit
     * @return true if hitBox collides with coin
     */
    public boolean collisionWithCoin(HitBox hitBox) {
        for (Coin coin : GameScreen.getCoinList()) {
            if(coin.getHitBox() != null && collision(hitBox, coin.getHitBox())) {
                coin.collectCoin();
                GameScreen.getCoinList().remove(coin);
                return true;
            }
        }
        return false;
    }


    /**
     * Checks if a hitBox collides with the coins
     * Coin gets removed when hit
     * @return true if hitBox collides with coin
     */
    public boolean collisionWithJumpingShoes(Player player) {
        HitBox hitBox = player.getHitBox();
        for (JumpingShoes shoes : GameScreen.getJumpingShoesList()) {
            if(shoes.getHitBox() != null && collision(hitBox, shoes.getHitBox())) {
                shoes.activatePowerUps(player);
                GameScreen.getJumpingShoesList().remove(shoes);
                return true;
            }
        }
        return false;
    }


    @Override
    public boolean collision(HitBox hitBox1, HitBox hitBox2) {

        int l1 = hitBox1.leftBoundary();
        int r1 = hitBox1.rightBoundary();
        int t1 = hitBox1.topBoundary();
        int b1 = hitBox1.bottomBoundary();

        int l2 = hitBox2.leftBoundary();
        int r2 = hitBox2.rightBoundary();
        int t2 = hitBox2.topBoundary();
        int b2 = hitBox2.bottomBoundary();

        if (r1 < l2 || r2 < l1) {return false;}
        return b1 <= t2 && b2 <= t1;

    }

    @Override
    public boolean collisionWithOldLadies(HitBox hitBox) {
        for (OldLady oldLady : GameScreen.getOldLadyList()){
            if (collision(oldLady.getHitBox(), hitBox)){
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean isInScreen(HitBox hitBox) {
        int screenHeight = (int) GameScreen.getScreenHeight();
        int screenWidth = (int) GameScreen.getWorldWidth();

        int leftX = hitBox.leftBoundary();
        int topY = hitBox.topBoundary();
        int rightX = hitBox.rightBoundary();
        int bottomY = hitBox.bottomBoundary();

        return leftX >= 0 && rightX <= screenWidth && topY <= screenHeight && bottomY >= 0;
    }

    @Override
    public boolean isOnGround(HitBox hitBox) {
        int groundHeight = (int) GameScreen.getGroundHeight();
        int bottomY = hitBox.bottomBoundary();

        return groundHeight == bottomY;
    }
}
