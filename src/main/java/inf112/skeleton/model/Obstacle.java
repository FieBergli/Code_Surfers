package inf112.skeleton.model;

public interface Obstacle {

    float startPosition();
    float endPosition();
    float speed();
    float getDistance();
    float getWidth();
    float getHeight();
    float getX();
    float getY();
    void move();
}
