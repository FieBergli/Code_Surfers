package inf112.skeleton.model;

import com.badlogic.gdx.math.Rectangle;

public class Suitcase implements Obstacle {
    private int startPosition;
    private int endPosition;
    private int speed;

    private int width = 100;
    private int height = 50;

    public Suitcase(int startPosition, int endPosition) {
        this.startPosition = startPosition;
        this.endPosition = endPosition;
        this.speed = speed;
    }

    @Override
    public int startPosition() {
        return startPosition;
    }

    @Override
    public int endPosition() {
        return endPosition;
    }

    @Override
    public int speed() {
        return speed;
    }

    @Override
    public int getDistance() {
        return endPosition - startPosition;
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
    public int getX() {
        return 0;
    }

    @Override
    public int getY() {
        return 0;
    }

    @Override
    public void move() {

    }
}
