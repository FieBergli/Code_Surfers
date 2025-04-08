package model.powerUps;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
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
    private long duration = 8000; // 5 seconds
    private int width = 50;
    private int height = 50;

    private boolean shoesUsed = false;

    private Player player;
    private CommonLogic logic = new CommonLogic();

    private ShapeRenderer shapeRenderer = new ShapeRenderer();

    public JumpingShoes(int x, Player player) {
        this.pos = new Position(x, (int) GameScreen.getGroundHeight());
        this.hitBox = new HitBox(pos, width, height);
        this.shoesTexture = new Texture("shoes.png");
        this.player = player;
        this.sprite = new Sprite(shoesTexture);
        this.sprite.setSize(width, height);
        sprite.setPosition(pos.x(), pos.y());
    }

    private void startTime() {
        if (!shoesUsed) {
            this.startTime = System.currentTimeMillis();
            shoesUsed = true;
            activatePowerUp();
        }
    }

    private void activatePowerUp() {
        player.setJumpStrength((int) GameScreen.getScreenHeight()/30);
        GameScreen.setGroundHeight((int) ((int) GameScreen.getScreenHeight()/1.55));
        player.jump();
    }
    private void deactivatePowerUp() {
        GameScreen.resetGroundHeight();
        player.resetJumpStrength();
    }

    private boolean isTimerDone() {
        return System.currentTimeMillis() - startTime >= duration;
    }

    public void render(SpriteBatch batch) {
        if (!logic.collision(player.getHitBox(), hitBox) && !shoesUsed) {
            batch.draw(shoesTexture, pos.x(), pos.y(), width, height);
        } else {
            startTime();

            batch.end();
            drawTimerBar();
            batch.begin();
            if (isTimerDone()) {
                deactivatePowerUp();
            }
        }
    }

    private void drawTimerBar() {
        float elapsed = System.currentTimeMillis() - startTime;
        float progress = Math.max(0, 1f - (elapsed / (float) duration)); // from 1.0 -> 0.0

        float totalWidth = 200;
        float barHeight = 20;
        float x = 20;
        float y = Gdx.graphics.getHeight() - 80;

        // Choose a color based on the remaining time
        Color color;
        if (progress > 0.7f) {
            color = Color.GREEN;
        } else if (progress > 0.2f) {
            color = Color.YELLOW;
        } else {
            color = Color.RED;
        }

        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(color);
        shapeRenderer.rect(x, y, totalWidth * progress, barHeight);
        shapeRenderer.end();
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
}
