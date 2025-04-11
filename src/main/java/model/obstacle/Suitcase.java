package model.obstacle;

import model.HitBox;
import model.Position;

public class Suitcase implements Obstacle {
    private final Position position;
    private final HitBox hitBox;

    private static final int WIDTH = 80;
    private static final int HEIGHT = 130;

    public Suitcase(Position position) {
        this.position = position;
        this.hitBox = new HitBox(position, WIDTH, (int)(HEIGHT * 0.7));
    }

    @Override
    public Position getPosition() {
        return position;
    }

    @Override
    public int getWidth() {
        return WIDTH;
    }

    @Override
    public int getHeight() {
        return HEIGHT;
    }

    @Override
    public HitBox getHitBox() {
        return hitBox;
    }

}
