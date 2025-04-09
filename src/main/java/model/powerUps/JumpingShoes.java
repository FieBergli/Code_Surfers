package model.powerUps;

import model.HitBox;
import model.Player;
import model.Position;
import view.GameScreen;

public class JumpingShoes implements PowerUpsModel {

    private final HitBox hitBox;
    private final Position pos;
    private long startTime;
    private final long duration = 6000; // 6 seconds
    private final int width = 50;
    private final int height = 50;

    private boolean shoesUsed = false;


    public JumpingShoes(int x) {
        this.pos = new Position(x, (int) GameScreen.getGroundHeight());
        this.hitBox = new HitBox(pos, width, height);
    }

    private void startTime() {
        if (!shoesUsed) {
            this.startTime = System.currentTimeMillis();
            shoesUsed = true;
        }
    }

    /**
     * Activates the power-up
     * Makes the player able to jump up on the roof
     * @param player the current player
     * @return true if there is time left on the timer
     */
    public boolean activatePowerUps(Player player) {
        if (!(System.currentTimeMillis() - startTime >= duration)) {
            activatePowerUp(player);
            return true;
        }
        else {deactivatePowerUp(player);}
        startTime();
        return false;
    }

    private void activatePowerUp(Player player) {
        if (player.getPosition().y() > GameScreen.getScreenHeight()/2){
            GameScreen.setGroundHeight(GameScreen.getRoofHeight());
            player.resetJumpStrength();
        }
        else{
            player.setJumpStrength((int) GameScreen.getScreenHeight()/25);
        }

    }
    private void deactivatePowerUp(Player player) {
        GameScreen.resetGroundHeight();
        player.resetJumpStrength();
    }

    /**
     * if the shoes are used
     * @return returns true if they are used
     */
    public boolean areShoesUsed() {
        return shoesUsed;
    }

    @Override
    public Position getPosition() {
        return pos;
    }

    @Override
    public float getWidth() {
        return width;
    }

    @Override
    public float getHeight() {
        return height;
    }

    @Override
    public boolean move() {
        return false;
    }

    @Override
    public HitBox getHitBox() {
        return hitBox;
    }

    /**
     * to be able to draw the timer for the shoes
     * @return progrss of the timer
     */
    public float getProgressForTimer(){
        float elapsed = System.currentTimeMillis() - startTime;
        float progress = Math.max(0, 1f - (elapsed / (float) duration)); // from 1.0 -> 0.0
        return progress;
    }
}
