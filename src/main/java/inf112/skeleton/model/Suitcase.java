package inf112.skeleton.model;

import com.badlogic.gdx.math.Rectangle;

public class Suitcase implements Obstacle {
    private Position position;

    private int width = 100;
    private int height = 50;

    public Suitcase(Position position) {
        this.position = position;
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
