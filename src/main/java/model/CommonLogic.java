package model;

import model.obstacle.Suitcase;
import view.GameScreen;

import java.util.ArrayList;
import java.util.List;

public class CommonLogic implements ICommonLogic{

    @Override
    public boolean collisionWithSuitcases(HitBox hitBox) {

        List<Suitcase> suitcases = new ArrayList<>(); // TODO get list of suitcases from suitcase when implemented
        for (Suitcase s : suitcases){
            HitBox suitcaseBox = s.getHitBox();
            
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


        boolean collisionX = !(r1 <= l2 || l1 >= r2);
        boolean collisionY = !(b1 >= t2 || t1 <= b2);

        return collisionX && collisionY;


//        boolean collisionX = false;
//        boolean collisionY = false;
//
//        // If l1 is left of l2
//        if (l1 <= l2){collisionX = r1 >= r2;}
//        // If l2 is left of l1
//        else {collisionX = r2 >= r1;}
//
//        // if t1 is lower than t2
//        if (t1 <= t2){collisionY = b1 >= b2;}
//        // if t2 is lower than t1
//        else{collisionY = b2 >= b1;}
//
//        return collisionX && collisionY;
    }

    @Override
    public boolean isInScreen(HitBox hitBox) {
        int screenHeight = (int) GameScreen.getScreenHeight();
        int screenWidth = (int) GameScreen.getWolrdWidth();

        int leftX = hitBox.leftBoundary();
        int topY = hitBox.topBoundary();
        int rightX = hitBox.rightBoundary();
        int bottomY = hitBox.bottomBoundary();

        return leftX >= 0 && rightX <= screenWidth && topY <= screenHeight && bottomY <= 0;
    }

    @Override
    public boolean isOnGround(HitBox hitBox) {
        int groundHeight = (int) GameScreen.getGroundHight();
        int bottomY = hitBox.bottomBoundary();

        return groundHeight == bottomY;
    }
}
