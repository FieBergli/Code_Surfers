package inf112.skeleton.model;

public class OldLady implements Obstacle{
    private Position startPosition;
    private Position endPosition;
    private Position position;
    private int speed;

    private int distance;
    private int width = 150;
    private int height = 150;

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
    public void move(float deltaTime) {
        int newX = (int) ( position.getX() + speed * deltaTime);
        position.setX(newX);

        if (position.getX() >= startPosition.getX() + distance || position.getX() <= startPosition.getX()) {
            speed = -speed;
        }
    }
}
