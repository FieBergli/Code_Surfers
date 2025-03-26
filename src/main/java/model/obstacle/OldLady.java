package model.obstacle;

import model.CommonLogic;
import model.HitBox;
import model.Position;
import view.GameScreen;

public class OldLady implements Obstacle {
    private Position startPosition;
    private Position position;
    private int speed;
    private int direction = 1;

    private int distance;
    private int width = 150;
    private int height = 150;

    private HitBox hitBox;
    CommonLogic commonLogic = new CommonLogic();

    public OldLady(Position position, int distance, int speed) {
        this.startPosition = position;
        this.position = new Position(position.x(), position.y());
        this.distance = distance;
        this.speed = speed;
        this.hitBox = new HitBox(position, width, height);
    }

    @Override
    public Position getPosition() {
        return position;
    }

    @Override
    public int getWidth() {
        return width;
    }

    @Override
    public int getHeight() {
        return height;
    }

    @Override
    public void move() {
        Position newPos = new Position(position.x() + (speed * direction), position.y());
        hitBox.updateHitBox(newPos);

        for (Suitcase suitcase : GameScreen.getSuitcaseList()) {
            if (commonLogic.collision(suitcase.getHitBox(), hitBox)) {
                direction *= -1;
                newPos = new Position(position.x() + (speed * direction), position.y());
                hitBox.updateHitBox(newPos);
                break;
            }
        }

        position = newPos;

        if (position.x() >= startPosition.x() + distance || position.x() <= startPosition.x() || !commonLogic.isInScreen(hitBox)) {
            direction *= -1;
        }

    }

    @Override
    public HitBox getHitBox() {
        return hitBox;
    }


}
