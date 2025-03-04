package inf112.skeleton.model;

public class OldLady implements Obstacle{
    private Position startPosition;
    private Position endPosition;
    private Position position;
    private int speed;

    private int distance;
    private int width = 100;
    private int height = 50;

    public OldLady(Position startPos, int distance, int speed) {
        this.startPosition = startPos;
        this.position = startPosition;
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

    }
}
