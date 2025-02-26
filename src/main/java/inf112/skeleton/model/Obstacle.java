package inf112.skeleton.model;

public interface Obstacle {

    float startPosition();
    float endPosition();
    float speed();
    float getDistance();
    float getWidth();
    float getHeight();
    void move();
}
