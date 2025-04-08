package model.obstacle;

import model.HitBox;
import model.Position;

public class Suitcase implements Obstacle {
    private final Position position;
    private final HitBox hitBox;

    private final int width = 80;
    private final int height = 130;

    public Suitcase(Position position) {
        this.position = position;
        this.hitBox = new HitBox(position, (int)(width * 0.85), (int)(height * 0.7));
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

    @Override
    public HitBox getHitBox() {
        return hitBox;
    }

}
