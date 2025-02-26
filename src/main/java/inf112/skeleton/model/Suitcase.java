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
    }

    @Override
    public int startPosition() {
        return 0;
    }

    @Override
    public int endPosition() {
        return 0;
    }

    @Override
    public int speed() {
        return 0;
    }

    @Override
    public int getDistance() {
        return 0;
    }

    @Override
    public int getWidth() {
        return 0;
    }

    @Override
    public int getHeight() {
        return 0;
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
