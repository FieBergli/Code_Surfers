package model.powerUps;

import model.HitBox;
import model.Position;

public class JumpingShoes {
    HitBox hitBox;
    Position pos;

    public JumpingShoes(Position pos) {
        this.pos = pos;
        this.hitBox = new HitBox(pos, 50, 50);
    }
}
