package model.obstacle;

import model.CommonLogic;
import model.HitBox;
import model.Position;

public class TicketInspector implements Obstacle{
    private Position position;
    private int width = 150;
    private int height = 150;

    private HitBox hitBox;


    public TicketInspector(Position position) {
        this.position = position;
        this.hitBox = new HitBox(position, (int) (width * 0.8), height);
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
    public void move() {}

    @Override
    public HitBox getHitBox() {
        return hitBox;
    }
}
