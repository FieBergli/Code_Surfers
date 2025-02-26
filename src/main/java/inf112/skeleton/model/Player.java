package inf112.skeleton.model;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import inf112.skeleton.controller.ControllablePlayerModel;

/**
 * Denne klassen holder spillerens posisjon og har en move() metode for å flytte
 * den
 */
public class Player implements ViewablePlayerModel, ControllablePlayerModel {
    private int x, y;
    private final int speed = 5; // dette er piksler per sekund

    private Texture texture;
    private Rectangle box;

    // for å bruke til jump
    private int velocityY = 0;
    private int accelerationY = 1;
    private int jump = -6;

    public Player(int startX, int startY) {
        this.x = startX;
        this.y = startY;
        this.texture = new Texture(Gdx.files.internal("obligator.png"));
        this.box = new Rectangle(1, 1, texture.getWidth(), texture.getHeight());
    }

    public void move(int deltaX, int deltaY, Ground ground) {
        int newX = x + deltaX * speed;
        int newY = y + deltaY * speed;

        // Sjekk om spilleren er innenfor skjermen
        if (checkIfInScreen(newX, newY) && !ground.checkCollision(newX, newY, 50, 50)) {
            this.x = newX;
            this.y = newY;
        }
    }

    // Metode for å sjekke om spilleren er innenfor skjermens grenser
    public boolean checkIfInScreen(float newX, float newY) {
        // float screenWidth = gameScreen.getScreenWidth();
        // float screenHeight = gameScreen.getScreenHeight();
        // TODO: gjør høyde og bredde ikke hardkoda
        return newX >= 0 && newX + 50 <= 800 && newY >= 0 && newY + 50 <= 600;
    }

    public void render(SpriteBatch batch) {
        batch.begin();
        batch.draw(texture, x, y);
        batch.end();
    }

    public void dispose() {
        texture.dispose();
    }

    @Override
    public void jump() {
        if (isOnPlatformGround()) {
            velocityY = jump;
        }
    }

    public void update(Ground ground) {
        velocityY += accelerationY;
        y += velocityY;

        if (y <= ground.getHeight()) {
            y = ground.getHeight();
            //render something
            velocityY = 0;
        }
    }


    @Override
    public void moveLeft() {

    }

    @Override
    public void moveRight() {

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
    public int getX() {
        return 0;
    }

    @Override
    public int getY() {
        return 0;
    }

    @Override
    public Rectangle playerBox() {
        return null;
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
        return false;
    }

    @Override
    public Object getSprite() {
        return null;
    }

    private void restrictMovement() {

    }

    private boolean isPlayerOutOfBounds() {
        return true;
    }
}
