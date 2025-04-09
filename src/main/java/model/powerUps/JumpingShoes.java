package model.powerUps;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import model.CommonLogic;
import model.HitBox;
import model.Player;
import model.Position;
import view.GameScreen;

public class JumpingShoes implements PowerUpsModel {

    private Sprite sprite;
    private Texture shoesTexture;

    private HitBox hitBox;
    private Position pos;
    private long startTime;
    private long duration = 6000; // 6 seconds
    private int width = 50;
    private int height = 50;

    private boolean shoesUsed = false;

    private Player player;
    private CommonLogic logic = new CommonLogic();

    private ShapeRenderer shapeRenderer = new ShapeRenderer();

    public JumpingShoes(int x) {
        this.pos = new Position(x, (int) GameScreen.getGroundHeight());
        this.hitBox = new HitBox(pos, width, height);

        //this.player = player;



    }

    private void startTime() {
        if (!shoesUsed) {
            this.startTime = System.currentTimeMillis();
            shoesUsed = true;
        }
    }

    public boolean activatePowerUps(Player player) {

        if (!areShoesActive()) {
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
     * @return returns true if they are still active
     */
    public boolean areShoesActive() {
        boolean timerDone = System.currentTimeMillis() - startTime >= duration;
        return !timerDone && shoesUsed;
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



//    public void renderJumpingShoes(SpriteBatch batch) {
//        for (JumpingShoes shoes : GameScreen.getJumpingShoesList()) {
//            if (!logic.collision(player.getHitBox(), hitBox) && !shoesUsed) {
//                batch.draw(shoesTexture, pos.x(), pos.y(), width, height);
//            } else {
//                if (activatePowerUps()) {
//                    drawTimerBar(batch, getProgressForTimer());
//                }
//            }
//        }
//
//    }
//
//    private void drawTimerBar(SpriteBatch batch, float progress) {
//        batch.end();
//
//
//        float totalWidth = 200;
//        float barHeight = 20;
//        float x = 20;
//        float y = Gdx.graphics.getHeight() - 80;
//
//        // Choose a color based on the remaining time
//        Color color;
//        if (progress > 0.7f) {
//            color = Color.GREEN;
//        } else if (progress > 0.2f) {
//            color = Color.YELLOW;
//        } else {
//            color = Color.RED;
//        }
//
//        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
//        shapeRenderer.setColor(color);
//        shapeRenderer.rect(x, y, totalWidth * progress, barHeight);
//        shapeRenderer.end();
//        batch.begin();
//    }
}
