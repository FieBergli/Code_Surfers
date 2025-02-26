package inf112.skeleton.model;

public interface Obstacle {

    int startPosition();
    int endPosition();
    int speed();
    int getDistance();
    int getWidth();
    int getHeight();
    int getX();
    int getY();
    void move();
}
