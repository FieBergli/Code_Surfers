package model.powerUps;

import model.HitBox;
import model.Position;

public class JumpingShoes {
    private HitBox hitBox;
    private Position pos;
    private float timeLeft;

    public JumpingShoes(Position pos) {
        this.pos = pos;
        this.hitBox = new HitBox(pos, 50, 50);
    }

    public float getTime(){
        return timeLeft;
    }

    public void startTime(float time){
        this.timeLeft = 1000;
    }



}
