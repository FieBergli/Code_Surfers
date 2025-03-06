package inf112.skeleton.model;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import inf112.skeleton.controller.ControllablePlayerModel;
import inf112.skeleton.view.GameScreen;
import inf112.skeleton.view.ViewablePlayerModel;

/**
 * This class holds the players position and has the methods to move() and jump()
 */
public class Player implements ViewablePlayerModel, ControllablePlayerModel {

    private Position position;
    private final int speed = 5; // pixels

    private Texture playerTextureLeft;
    private Texture playerTextureRight;
    private Texture currentPlayerTexture;

    // variables for jumping:
    private float velocityY = 0;
    private boolean isJumping = false;
    private final int jumpStrength = (int) GameScreen.getScreenHeight()/60;
    private final float gravityForce = 0.5f;

    public Player(int startX, int startY) {
        this.position = new Position(startX, startY);

        this.playerTextureLeft = new Texture("touristLeft.png");
        this.playerTextureRight = new Texture("touristRight.png");
        this.currentPlayerTexture = playerTextureRight;
    }

    /**
     * Renders the player on the screen
     * Used in the GameScreen class
     * @param batch the spritebatch to render the player on
     */
    public void render(SpriteBatch batch) {
        //batch.begin();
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
    }

    @Override
    public void jump() {
        if (!isJumping) {
            velocityY = jumpStrength;  // Gives the player the starting velocity of the jump
            isJumping = true;  // Stops the player from jumping again until she lands
        }
    }

    private void gravity() {
        if (!isOnPlatformGround() || velocityY > 0) {
            velocityY -= gravityForce; // Reduces the velocity of the jump over time (mimic gravity)
            position.setY(position.getY() + (int) velocityY);
        }

        if (isOnPlatformGround() && velocityY <= 0) { // Resets the velocity and the jump after landing
            velocityY = 0;
            isJumping = false;
        }
    }

    @Override
    public void move(int deltaX) {
        int newX = position.getX() + deltaX * speed;
        Position newPos = new Position(newX, position.getY());

        if (checkIfInScreen(newPos)) {
            position = newPos;
        }

        if (deltaX > 0) {
            currentPlayerTexture = playerTextureRight;
        } else if (deltaX < 0) {
            currentPlayerTexture = playerTextureLeft;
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
    private boolean checkIfInScreen(Position pos) {
        // TODO implement
        return true;
    }

}
