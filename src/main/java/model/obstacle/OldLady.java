package model.obstacle;

import model.CommonLogic;
import model.HitBox;
import model.Position;

public class OldLady implements Obstacle {
    private Position startPosition;
    private Position position;
    private int speed;
    private int direction = 1;

    private int distance;
    private int width = 150;
    private int height = 150;

    private HitBox hitBox;
    public CommonLogic commonLogic = new CommonLogic();

    public OldLady(Position position, int distance, int speed) {
        this.startPosition = position;
        this.position = new Position(position.x(), position.y());
        this.distance = distance;
        this.speed = speed;
        this.hitBox = new HitBox(position, (int)(width * 0.8), height);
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
        HitBox newHitBox = hitBox.moveHitBox(newPos);

        if (commonLogic.collisionWithSuitcases(newHitBox) || commonLogic.collisionWithTicketInspector(newHitBox)){
            direction *= -1;
            position = new Position(position.x() + (speed * direction), position.y());
            hitBox = hitBox.moveHitBox(position);
        }

        newPos = new Position(position.x() + (speed * direction), position.y());
        newHitBox = hitBox.moveHitBox(newPos);


        if (newPos.x() >= startPosition.x() + distance || newPos.x() <= startPosition.x() || !commonLogic.isInScreen(newHitBox)) {
            direction *= -1;
            position = new Position(position.x() + (speed * direction), position.y());
            hitBox = hitBox.moveHitBox(position);
        }
        else {
            position = newPos;
            hitBox = newHitBox;
        }

    }

    @Override
    public HitBox getHitBox() {
        return hitBox;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        OldLady oldLady = (OldLady) obj;
        return position.equals(oldLady.position) && width == oldLady.width && height == oldLady.height && oldLady.speed == speed;
    }
}
