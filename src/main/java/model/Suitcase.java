package model;

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.Rectangle;
import view.GameScreen;

public class Suitcase implements Obstacle {
    private Position position;

    private int width = 130;
    private int height = 130;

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
    public void move(float deltaTime) {

    }

}
