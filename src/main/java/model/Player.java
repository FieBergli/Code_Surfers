package model;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import controller.ControllablePlayerModel;
import view.GameScreen;
import view.ViewablePlayerModel;

/**
 * This class holds the players position and has the methods to move() and jump()
 */
public class Player implements ViewablePlayerModel, ControllablePlayerModel {

    private Position position;
    private final int speed = 5; // pixels

    private Texture playerTextureLeft;
    private Texture playerTextureRight;
    private Texture currentPlayerTexture;

    private Texture[] playerWalkTextures;
    private Texture[] playerWalkRTextures;
    private int walkFrameIndex = 0;
    private float elapsedTime = 0;
    private final float walkAnimationSpeed = 0.25f; // Adjust for desired speed

    private int lastDirection = 1; // 1 for right, -1 for left

    // variables for jumping:
    private float velocityY = 0;
    private boolean isJumping = false;
    private final int jumpStrength = (int) GameScreen.getScreenHeight()/40;
    private final float gravityForce = 0.5f;
    private Sprite sprite;

    public Player(int startX, int startY) {
        this.position = new Position(startX, startY);

        this.playerTextureLeft = new Texture("touristLeft.png");
        this.playerTextureRight = new Texture("touristRight.png");
        sprite = new Sprite(playerTextureRight);
        sprite.setSize(120, 175);
        sprite.setPosition(position.getX(), position.getY());
        this.currentPlayerTexture = playerTextureRight;

        // Load walking textures
        playerWalkTextures = new Texture[]{
                new Texture("playerWalk1.png"),
                new Texture("playerWalk2.png"),
                new Texture("playerWalk3.png"),
                new Texture("playerWalk4.png")
        };
        playerWalkRTextures = new Texture[]{
                new Texture("playerWalkR1.png"),
                new Texture("playerWalkR2.png"),
                new Texture("playerWalkR3.png"),
                new Texture("playerWalkR4.png")
        };
    }

    /**
     * Renders the player on the screen
     * Used in the GameScreen class
     * @param batch the spritebatch to render the player on
     */
    public void render(SpriteBatch batch, float delta) {
        //batch.begin();
        elapsedTime += delta;
//        sprite.draw(batch);
        batch.draw(currentPlayerTexture, position.getX(), position.getY());
        gravity();
        //batch.end();
    }

    /**
     * Disposes the player textures to free up memory
     * Used in the GameScreen class
     */
    public void dispose() {
        playerTextureLeft.dispose();
        playerTextureRight.dispose();
        for (Texture texture : playerWalkTextures) {
            texture.dispose();
        }
        for (Texture texture : playerWalkRTextures) {
            texture.dispose();
        }
    }

    @Override
    public void jump() {
        if (!isJumping) {
            velocityY = jumpStrength;  // Gives the player the starting velocity of the jump
            isJumping = true;  // Prevents jumping again until landing
        }
    }

    private void gravity() {
        if (!isOnPlatformGround() || velocityY > 0) {
            velocityY -= gravityForce; // Reduces the velocity of the jump over time (mimic gravity)
            position.setY(position.getY() + (int) velocityY);
            sprite.setY(position.getY());
        }

        if (isOnPlatformGround() && velocityY <= 0) { // Resets the velocity and the jump after landing
            velocityY = 0;
            isJumping = false;
        }
    }

    @Override
    public void move(int deltaX) {

        if (deltaX != 0 && !isJumping) {
            lastDirection = deltaX > 0 ? 1 : -1; // Track last movement direction

            if (elapsedTime >= walkAnimationSpeed) {
                walkFrameIndex = (walkFrameIndex + 1) % playerWalkTextures.length;
                elapsedTime = 0; // Reset animation timer
            }

            if (lastDirection == -1) {
                currentPlayerTexture = playerWalkTextures[walkFrameIndex];
            } else {
                currentPlayerTexture = playerWalkRTextures[walkFrameIndex];
            }
            sprite.setTexture(currentPlayerTexture);

        } else {
            currentPlayerTexture = (lastDirection > 0) ? playerTextureRight : playerTextureLeft;
        }

        if (deltaX < 0 && position.getX() <= GameScreen.getCameraX() - (GameScreen.getScreenWidth() / 2) - sprite.getWidth()) {
            deltaX = 0;
        }


        int newX = position.getX() + deltaX * speed;
        Position newPos = new Position(newX, position.getY());

        if (checkIfInScreen(newPos)) {
            position = newPos;
            sprite.setPosition(position.getX(), position.getY());
        }
    }

    @Override
    public GameState getGameState() {
        return null;
    }

    @Override
    public GameState setGameState(GameState newState) {
        return null;
    }

    @Override
    public Position getPosition() {
        return this.position;
    }

    @Override
    public boolean isAlive() {
        return false;
    }

    @Override
    public int getLives() {
        return 0;
    }

    @Override
    public boolean isOnPlatformGround() {
        return position.getY() == GameScreen.getGroundHight();
    }

    @Override
    public boolean isLegalMove(Position pos) {
        return checkIfInScreen(pos);
    }

    // Method to check if the player is within the screen
    private boolean checkIfInScreen(Position pos) { return pos.getX() + sprite.getWidth() <= GameScreen.WORLD_WIDTH; }

}
