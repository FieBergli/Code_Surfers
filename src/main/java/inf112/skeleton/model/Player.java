package inf112.skeleton.model;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import inf112.skeleton.controller.ControllablePlayerModel;
import inf112.skeleton.view.GameScreen;
import inf112.skeleton.view.ViewablePlayerModel;

/**
 * Denne klassen holder spillerens posisjon og har en move() metode for å flytte
 * den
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
    private final int jumpStrength = (int) GameScreen.getScreenHeight()/30;
    private final float gravityForce = 0.5f;


    public Player(int startX, int startY) {
        this.position = new Position(startX, startY);

        this.playerTextureLeft = new Texture("touristLeft.png");
        this.playerTextureRight = new Texture("touristRight.png");
        this.currentPlayerTexture = playerTextureRight;
    }



    public void render(SpriteBatch batch) {
        //batch.begin();
        batch.draw(currentPlayerTexture, position.getX(), position.getY());
        gravity();
        //batch.end();
    }

    public void dispose() {
        playerTextureLeft.dispose();
        playerTextureRight.dispose();
    }

    @Override
    public void jump() {
        if (!isJumping) {
            velocityY = jumpStrength;  // Gir spilleren en start-hastighet oppover
            isJumping = true;  // Hindrer nytt hopp før spilleren lander
        }
    }

    public void gravity() {
        if (!isOnPlatformGround() || velocityY > 0) {
            velocityY -= gravityForce; // Reduser hastighet over tid (gravitasjon)
            position.setY(position.getY() + (int) velocityY);
        }

        if (isOnPlatformGround() && velocityY <= 0) { // Nullstilles kun når spilleren lander naturlig
            velocityY = 0;
            isJumping = false;
        }
    }

    @Override
    public void move(int deltaX) {
        if (deltaX < 0 && position.getX() <= GameScreen.getCameraX() - (GameScreen.getScreenWidth() / 2) - playerTextureLeft.getWidth()) {
            deltaX = 0;
        }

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

    // Metode for å sjekke om spilleren er innenfor skjermens grenser
    private boolean checkIfInScreen(Position pos) {
        // float screenWidth = gameScreen.getScreenWidth();
        // float screenHeight = gameScreen.getScreenHeight();
        // TODO: gjør høyde og bredde ikke hardkoda
        //return newX >= 0 && newX + 50 <= screen.getScreenWidth() && newY >= 0 && newY + 50 <= screen.getScreenHeight();
        return pos.getX() + playerTextureRight.getWidth() <= GameScreen.WORLD_WIDTH;
    }


    private void restrictMovement() {
    }

    private boolean isPlayerOutOfBounds() {
        return true;
    }
}
