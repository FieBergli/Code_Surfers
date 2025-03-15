package model;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import controller.ControllablePlayerModel;
import view.GameScreen;
import view.ViewablePlayerModel;

/**
 * This class holds the players position and has the methods to move() and jump()
 */
public class Player implements ViewablePlayerModel, ControllablePlayerModel {
    private final int speed = 7; // pixels

    private Sprite sprite;
    private Texture playerTextureLeft;
    private Texture playerTextureRight;
    private Texture currentPlayerTexture;

    private Animation<TextureRegion> walkAnimationLeft;
    private Animation<TextureRegion> walkAnimationRight;
    private float elapsedTime = 0;
    private final float walkAnimationSpeed = 0.25f; // Adjust for desired speed

    private int lastDirection = 1; // 1 for right, -1 for left

    // variables for jumping:
    private float velocityY = 0;
    boolean isJumping = false;
    private final int jumpStrength = (int) GameScreen.getScreenHeight()/40;
    private final float gravityForce = 0.5f;

    public Player(int startX, int startY) {
        this.playerTextureLeft = new Texture("touristLeft.png");
        this.playerTextureRight = new Texture("touristRight.png");

        sprite = new Sprite(playerTextureRight);
        //sprite.setSize(120, 175); //TODO: change to dynamic
        sprite.setPosition(startX, startY);

        // Load walking animations
        walkAnimationLeft = createAnimation("playerWalk", 4);
        walkAnimationRight = createAnimation("playerWalkR", 4);

    }
    private Animation<TextureRegion> createAnimation(String baseFileName, int frameCount) {
        TextureRegion[] frames = new TextureRegion[frameCount];
        for (int i = 0; i < frameCount; i++) {
            frames[i] = new TextureRegion(new Texture(baseFileName + (i + 1) + ".png"));
        }
        return new Animation<>(walkAnimationSpeed, frames);
    }

    /**
     * Renders the player on the screen
     * Used in the GameScreen class
     * @param batch the spritebatch to render the player on
     */
    public void render(SpriteBatch batch) {
//        elapsedTime += delta;
        sprite.draw(batch);
//        update(elapsedTime);
//        gravity();
        // det eneste render skal gjøre er å tegne, egen funksjon til å oppdatere player
    }

    public void update(float delta) {
        elapsedTime += delta;
        gravity();
    }

    /**
     * Disposes the player textures to free up memory
     * Used in the GameScreen class
     */
    public void dispose() {
        playerTextureLeft.dispose();
        playerTextureRight.dispose();
        for (TextureRegion frame : walkAnimationLeft.getKeyFrames()) {
            frame.getTexture().dispose();
        }
        for (TextureRegion frame : walkAnimationRight.getKeyFrames()) {
            frame.getTexture().dispose();
        }
    }

    @Override
    public boolean jump() {
        if (!isJumping) {
            velocityY = jumpStrength;  // Gives the player the starting velocity of the jump
            isJumping = true;  // Prevents jumping again until landing
            return true;
        }
        return false;
    }

    private void gravity() {
        if (!isOnPlatformGround() || velocityY > 0) {
            velocityY -= gravityForce; // Reduces the velocity of the jump over time (mimic gravity)
            sprite.setY(sprite.getY() + (int) velocityY);
        }

        if (isOnPlatformGround() && velocityY <= 0) { // Resets the velocity and the jump after landing
            velocityY = 0;
            isJumping = false;
        }
    }

    @Override
    public void move(int deltaX) {

        if (deltaX != 0 && !isJumping) {
            lastDirection = deltaX > 0 ? 1 : -1;
            TextureRegion currentFrame = (lastDirection == 1)
                    ? walkAnimationRight.getKeyFrame(elapsedTime, true)
                    : walkAnimationLeft.getKeyFrame(elapsedTime, true);
            sprite.setRegion(currentFrame);
        }
        else {
            sprite.setRegion(lastDirection > 0 ? playerTextureRight : playerTextureLeft);
        }

        if (deltaX < 0 && sprite.getX() <= GameScreen.getCameraX() - (GameScreen.getScreenWidth() / 2) - sprite.getWidth()) {
            deltaX = 0;
        }

        int newX = (int) sprite.getX() + deltaX * speed;
        if (checkIfInScreen(new Position(newX, (int) sprite.getY()))) {
            sprite.setX(newX);
        }
    }

    @Override
    public GameState getGameState() {return null;}

    @Override
    public GameState setGameState(GameState newState) {return null;}

    @Override
    public Position getPosition() {
        return new Position((int)sprite.getX(), (int)sprite.getY());
    }

    @Override
    public boolean isAlive() {return false;}

    @Override
    public int getLives() {return 0;}

    @Override
    public boolean isOnPlatformGround() { return sprite.getY() == GameScreen.getGroundHeight(); }

    @Override
    public boolean isLegalMove(Position pos) {
        return checkIfInScreen(pos);
    }
    private boolean checkIfInScreen(Position pos) { return pos.getX() + sprite.getWidth() <= GameScreen.WORLD_WIDTH; }

}
