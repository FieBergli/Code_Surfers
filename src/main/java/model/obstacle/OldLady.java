package model.obstacle;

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

    public OldLady(Position startPos, int distance, int speed) {
        this.startPosition = startPos;
        this.position = startPos;
        this.distance = distance;
        this.speed = speed;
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
            position = new Position(position.x() + (speed * direction), position.y());

            if (position.x() >= startPosition.x() + distance || position.x() <= startPosition.x() || !checksIfInScreen(position) ) {
                direction *= -1;
            }
    }


    private boolean checksIfInScreen(Position pos) {
        return !(pos.x() + width < 0 || pos.x() + width > GameScreen.getWolrdWidth());
    }


}
