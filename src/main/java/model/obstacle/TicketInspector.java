package model.obstacle;

import model.CommonLogic;
import model.HitBox;
import model.Position;

public class TicketInspector implements Obstacle{
    private final Position position;
    private final int width = 150;
    private final int height = 150;
    private final HitBox hitBox;

    public TicketInspector(Position position) {
        this.position = position;
        this.hitBox = new HitBox(position, width, height);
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
    public HitBox getHitBox() {
        return hitBox;
    }
}
