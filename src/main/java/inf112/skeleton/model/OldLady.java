package inf112.skeleton.model;

public class OldLady implements Obstacle{
    private Position startPosition;
    private Position endPosition;
    private Position position;
    private int speed;
    private int direction = 1;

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
        int x = (int) (position.getX() + (speed * deltaTime * direction));

        // Hvis vi når en av grensene, juster posisjonen nøyaktig og snu retningen
        if (x >= position.getX() + distance) {
            x = position.getX() + distance; // Sikrer at vi ikke går forbi grensen
            direction = -1; // Snu til venstre
        } else if (x <= position.getX()) {
            x = position.getX(); // Sikrer at vi ikke går forbi grensen
            direction = 1; // Snu til høyre
        }

        position.setX(x);
    }
}
