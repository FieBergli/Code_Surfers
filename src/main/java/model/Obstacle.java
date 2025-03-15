package inf112.skeleton.model;

public interface Obstacle {

    Position getPosition();

    int getWidth();
    int getHeight();

    void move(float deltaTime);
}
