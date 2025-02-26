package inf112.skeleton.model;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import inf112.skeleton.controller.ControllablePlayerModel;
import inf112.skeleton.view.GameScreen;

import java.awt.*;

/**
 * Denne klassen holder spillerens posisjon og har en move() metode for å flytte
 * den
 */
public class Player implements ViewablePlayerModel, ControllablePlayerModel {
    private float x, y;
    private final float speed = 5; // dette er piksler per sekund

    private Texture texture;

    public Player(float startX, float startY) {
        this.x = startX;
        this.y = startY;
        this.texture = new Texture(Gdx.files.internal("obligator.png"));
    }

    public void move(float deltaX, float deltaY, Ground ground) {
        float newX = x + deltaX * speed;
        float newY = y + deltaY * speed;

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
