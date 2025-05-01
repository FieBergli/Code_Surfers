package model.obstacle;

import model.CommonLogic;
import model.HitBox;
import model.Position;

public class OldLady implements Obstacle {
    private final Position startPosition;
    private Position position;
    private final int speed;
    private int direction = 1;

    private final int distance;
    private static final int WIDTH = 170;
    private static final int HEIGHT = 160;

    private HitBox hitBox;
    public static CommonLogic commonLogic = new CommonLogic();

    public OldLady(Position position, int distance, int speed) {
        this.startPosition = position;
        this.position = position != null ? new Position(position.x(), position.y()) : null;
        this.distance = distance;
        this.speed = speed;
        this.hitBox = new HitBox(position, (int) (WIDTH * 0.65), (int) (HEIGHT * 0.6));
    }

    @Override
    public Position getPosition() {
        return position;
    }

    @Override
    public int getWidth() {
        return WIDTH;
    }

    @Override
    public int getHeight() {
        return HEIGHT;
    }

    /**
     * Moves the OldLady in a given distance and changes direction if oldLady hits other obstacles
     */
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
}
