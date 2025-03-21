package model;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import controller.ControllablePlayerModel;
import view.GameScreen;
import view.ViewablePlayerModel;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

/**
 * This class holds the players position and has the methods to move() and jump()
 */
public class Player implements ViewablePlayerModel, ControllablePlayerModel {
    private final int speed = 7; // pixels

    private Sprite player;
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
    private boolean isJumping = false;
    private final int jumpStrength = (int) GameScreen.getScreenHeight()/40;
    private final float gravityForce = 0.5f;

    public Player(int startX, int startY) {
        this.playerTextureLeft = new Texture("touristLeft.png");
        this.playerTextureRight = new Texture("touristRight.png");

        player = new Sprite(playerTextureRight);
        //sprite.setSize(120, 175); //TODO: change to dynamic
        player.setPosition(startX, startY);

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
        player.draw(batch);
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
    public void jump() {
        if (!isJumping) {
            velocityY = jumpStrength;  // Gives the player the starting velocity of the jump
            isJumping = true;  // Prevents jumping again until landing
        }
    }

    private void gravity() {
        if (!isOnPlatformGround() || velocityY > 0) {
            velocityY -= gravityForce;
            player.setY(player.getY() + (int) velocityY);

            if (isLandingOnSuitcase((int)player.getX())) {
                velocityY = 0;
                isJumping = false;
                return;
            }
        }

        if (isJumping && !aboveGround()) {
            velocityY = 0;
            return;
        }

        if (player.getY() < GameScreen.getGroundHight()) {
            player.setY(GameScreen.getGroundHight());
            velocityY = 0;
            isJumping = false;
        }
    }

    private boolean aboveGround() {
        if (player.getY() > GameScreen.getGroundHight()) {
            return true;
        }
        isJumping = false;
        return false;
    }

    private boolean isLandingOnSuitcase(int newX) {
        List<Suitcase> suitcases = GameScreen.getSuitcases();
        for (Suitcase suitcase : suitcases) {
            Position suitcasePosition = suitcase.getPosition();
            float suitcaseTopY = suitcasePosition.getY() + suitcase.getHeight() * 0.66f;

            boolean isFalling = velocityY <= 0;
            boolean isAboveSuitcase = player.getY() >= suitcaseTopY;
            boolean willLandOnSuitcase = (player.getY() + velocityY) <= suitcaseTopY;
            boolean isWithinSuitcaseWidth = newX > suitcasePosition.getX() - suitcase.getWidth() / 3 &&
                    newX < suitcasePosition.getX() + suitcase.getWidth() / 3;


            if (isFalling && isAboveSuitcase && willLandOnSuitcase && isWithinSuitcaseWidth) {
                player.setY(suitcaseTopY);
                return true;
            }
        }

        return false;
    }

    private boolean collidesWithSuitcase(int newX){
        List<Suitcase> suitcases = GameScreen.getSuitcases();
        Rectangle playerBounds = new Rectangle(
                newX, (int)player.getY(),
                (int)player.getWidth() / 2, (int)player.getHeight() / 2);

//        Suitcase landingSuitcase = null;

        for (Suitcase suitcase : suitcases) {
            Position suitcasePosition = suitcase.getPosition();
            float suitcaseTopY = suitcasePosition.getY() + suitcase.getHeight() * 0.66f;
            Rectangle suitcaseBounds = new Rectangle(
                    suitcasePosition.getX(), suitcasePosition.getY(),
                    suitcase.getWidth() / 2, suitcase.getHeight() / 2);

            boolean isStandingOnTop = Math.abs(player.getY() - suitcaseTopY) < 0.5f;

            if (playerBounds.intersects(suitcaseBounds) && !isStandingOnTop) {
                return true;
            }

//            boolean isFalling = velocityY <= 0;
//            boolean isAboveSuitcase = player.getY() >= suitcaseTopY;
//            boolean willLandOnSuitcase = (player.getY() + velocityY) <= suitcaseTopY;
//            boolean isWithinSuitcaseWidth = newX > suitcasePosition.getX() - suitcase.getWidth() / 3
//                    && newX < suitcasePosition.getX() + suitcase.getWidth() / 3;
//
//            if (isFalling && isAboveSuitcase && willLandOnSuitcase && isWithinSuitcaseWidth) {
//                landingSuitcase = suitcase;
//            }
//        }
//
//        if (landingSuitcase != null) {
//            player.setY(landingSuitcase.getPosition().getY() + landingSuitcase.getHeight() * 0.66f);
//            velocityY = 0;
//            isJumping = false;
//            return true;
        }

        return false;
    }


    @Override
    public void move(int deltaX) {
        if (deltaX != 0 && !isJumping) {
            lastDirection = deltaX > 0 ? 1 : -1;
            TextureRegion currentFrame = (lastDirection == 1)
                    ? walkAnimationRight.getKeyFrame(elapsedTime, true)
                    : walkAnimationLeft.getKeyFrame(elapsedTime, true);
            player.setRegion(currentFrame);
        } else {
            player.setRegion(lastDirection > 0 ? playerTextureRight : playerTextureLeft);
        }

        if (deltaX < 0 && player.getX() <= GameScreen.getCameraX() - (GameScreen.getScreenWidth() / 2) - player.getWidth()) {
            deltaX = 0;
        }

        int newX = (int) player.getX() + deltaX * speed;
        if (checkIfInScreen(new Position(newX, (int) player.getY()))) {
            if (!collidesWithSuitcase(newX)) {
                player.setX(newX);
            }
        }
    }

    @Override
    public GameState getGameState() {return null;}

    @Override
    public GameState setGameState(GameState newState) {return null;}

    @Override
    public Position getPosition() {
        return new Position((int) player.getX(), (int) player.getY());
    }

    @Override
    public boolean isAlive() {return false;}

    @Override
    public int getLives() {return 0;}

    @Override
    public boolean isOnPlatformGround() { return player.getY() == GameScreen.getGroundHight();}

//            || isStandingOnSuitcase(); }
//
//    private boolean isStandingOnSuitcase() {
//        for (Suitcase suitcase : GameScreen.getSuitcases()) {
//            if (player.getY() == suitcase.getPosition().getY() + suitcase.getHeight() &&
//                    player.getX() + player.getWidth() > suitcase.getPosition().getX() &&
//                    player.getX() < suitcase.getPosition().getX() + suitcase.getWidth()) {
//                return true;}
//        }return false;
//    }

    @Override
    public boolean isLegalMove(Position pos) {
        return checkIfInScreen(pos);
    }

    private boolean checkIfInScreen(Position pos) { return pos.getX() + player.getWidth() <= GameScreen.WORLD_WIDTH; }

}
