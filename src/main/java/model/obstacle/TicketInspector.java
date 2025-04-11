package model.obstacle;
import model.HitBox;
import model.Position;

public class TicketInspector implements Obstacle{
    private final Position position;
    private static final int WIDTH = 150;
    private static final int HEIGHT = 250;
    private final HitBox hitBox;

    public TicketInspector(Position position) {
        this.position = position;
        this.hitBox = new HitBox(position, WIDTH, HEIGHT);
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
