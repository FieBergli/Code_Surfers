package model;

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
    public void move() {
            // Oppdater posisjonen basert på retning og fart
            position = new Position(position.getX() + (speed * direction), position.getY());

            // Sjekk om OldLady har nådd endepunktet, snu retningen hvis nødvendig
            if (position.getX() >= startPosition.getX() + distance || position.getX() <= startPosition.getX()) {
                direction *= -1; // Snu retningen
            }
    }

}
