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
    private final int speed = 5; // dette er piksler per sekund

    private Texture playerTextureLeft;
    private Texture playerTextureRight;

    private Texture currentPlayerTexture;

    // for å bruke til jump
    private int gravity;
    private int jump;

    public Player(int startX, int startY) {
        this.position = new Position(startX, startY);
        this.playerTextureLeft = new Texture("touristLeft.png");
        this.playerTextureRight = new Texture("touristRight.png");
        this.currentPlayerTexture = playerTextureRight;
        this.gravity = (int) GameScreen.getScreenHeight() / 50;
        this.jump = (int) GameScreen.getScreenHeight() / 10;
    }



    public void render(SpriteBatch batch) {
        //batch.begin();
        batch.draw(currentPlayerTexture, position.getX(), position.getY());
        //batch.end();
    }

    public void dispose() {
        playerTextureLeft.dispose();
        playerTextureRight.dispose();
    }

    @Override
    public void jump() {
        Position newPos = new Position(position.getX(), position.getY() + jump);
        if (isOnPlatformGround() && isLegalMove(newPos)) {
            position = newPos;
        }
    }

    public void gravity() {
        if (!isOnPlatformGround()){
            position.setY(position.getY() - gravity);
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
        return false;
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
        return true;
    }


    private void restrictMovement() {
    }

    private boolean isPlayerOutOfBounds() {
        return true;
    }
}
