package inf112.skeleton.model;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.Screen;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import inf112.skeleton.controller.ControllablePlayerModel;
import inf112.skeleton.view.GameScreen;

/**
 * Denne klassen holder spillerens posisjon og har en move() metode for å flytte
 * den
 */
public class Player implements ViewablePlayerModel, ControllablePlayerModel {
    //private int x, y;
    private Position position;
    private final int speed = 5; // dette er piksler per sekund

    private final Texture player;
    //private final Rectangle box;

    // for å bruke til jump
    private int velocityY = 0;
    private int gravity;
    private int jump;


    public Player(int startX, int startY) {
        this.position = new Position(startX, startY);
        this.player = GameScreen.playerTexture;
        //this.box = new Rectangle(x, y, player.getWidth(), player.getHeight());
    }

    public void calculateGravityJump(GameScreen screen) {
        gravity = (int) screen.getScreenHeight() / 50;
        jump = (int) screen.getScreenHeight() / 10;
    }

    // Metode for å sjekke om spilleren er innenfor skjermens grenser
    public boolean checkIfInScreen(int newX, int newY, GameScreen screen) {
        // float screenWidth = gameScreen.getScreenWidth();
        // float screenHeight = gameScreen.getScreenHeight();
        // TODO: gjør høyde og bredde ikke hardkoda
        return newX >= 0 && newX + 50 <= screen.getScreenWidth() && newY >= 0 && newY + 50 <= screen.getScreenHeight();
    }

    public void render(SpriteBatch batch) {
        batch.begin();
        batch.draw(player, position.getX(), position.getY());
        batch.end();
    }

    public void dispose() {
        player.dispose();
    }

    @Override
    public void jump() {
        if (isOnPlatformGround()) {
            position.setY(position.getY() + jump);
        }
    }

    public void gravity() {
        if (!isOnPlatformGround()){
            position.setY(position.getY() - gravity);
        }
    }

    public void getPlayerPosition() {

    }

    @Override
    public void move(int deltaX, GameScreen screen) {
        int newX = x + deltaX * speed;

        if (checkIfInScreen(newX, y, screen)) {
            this.x = newX;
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
    public int getX() {
        return this.x;
    }

    @Override
    public int getY() {
        return this.y;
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
