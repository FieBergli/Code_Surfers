package inf112.skeleton.model;

public class OldLady implements Obstacle{
    private float startPosition;
    private float endPosition;
    private float speed;

    private float width = 100;
    private float height = 50;

    public OldLady(float startPosition, float endPosition, float speed) {
        this.startPosition = startPosition;
        this.endPosition = endPosition;
        this.speed = speed;
    }

    @Override
    public float startPosition() {
        return startPosition;
    }

    @Override
    public float endPosition() {
        return endPosition;
    }

    @Override
    public float speed() {
        return speed;
    }

    @Override
    public float getDistance() {
        return endPosition - startPosition;
    }

    @Override
    public float getWidth() {
        return width;
    }

    @Override
    public float getHeight() {
        return height;
    }

    @Override
    public float getX() {
        return 0;
    }

    @Override
    public float getY() {
        return 0;
    }

    @Override
    public boolean collision(Player player) {
        return false;
    }

    @Override
    public void move() {

    }
}
