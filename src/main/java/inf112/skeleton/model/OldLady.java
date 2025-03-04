package inf112.skeleton.model;

public class OldLady implements Obstacle{
    private int startPosition;
    private int speed;
    private int distance;

    private int width = 100;
    private int height = 100;

    private int x;
    private int y = 50;

    public OldLady(int startPosition, int distance, int speed) {
        this.startPosition = startPosition;
        this.distance = distance;
        this.speed = speed;
        this.x = startPosition;
    }

    @Override
    public int startPosition() {
        return startPosition;
    }

    @Override
    public int endPosition() {
        return startPosition + distance;
    }

    @Override
    public int speed() {
        return speed;
    }

    @Override
    public int getDistance() {
        return distance;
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
        return x;
    }

    @Override
    public int getY() {
        return y;
    }

    @Override
    public void move() {

    }
}
