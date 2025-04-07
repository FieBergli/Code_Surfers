package model;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import controller.ControllablePlayerModel;
import view.GameScreen;
import view.ViewablePlayerModel;

import java.time.LocalDateTime;

/**
 * This class holds the players position and has the methods to move() and jump()
 */
public class Player implements ViewablePlayerModel, ControllablePlayerModel, LifeHandler {
    private final int speed = 7; // pixels

    private final Sprite playerSprite;
    private final Texture playerTextureLeft;
    private final Texture playerTextureRight;

    private final Animation<TextureRegion> walkAnimationLeft;
    private final Animation<TextureRegion> walkAnimationRight;
    private float elapsedTime = 0;

    private int lastDirection = 1;// 1 for right, -1 for left

    // variables for jumping:
    private float velocityY = 0;
    public boolean isJumping = false;
    private final int jumpStrength = (int) GameScreen.getScreenHeight()/40;
    private static final float gravityForce = 0.5f;

    private final CommonLogic commonLogic = new CommonLogic();
    private HitBox hitBox;
    private Position position;

    private int playerHeight, playerWidth;
    private int lives = 3;
    private boolean isAlive = true;
    private LocalDateTime invincibleUntil = LocalDateTime.now();

    public Player(int startX, int startY) {
        this.playerTextureLeft = new Texture("touristLeft.png");
        this.playerTextureRight = new Texture("touristRight.png");

        playerSprite = new Sprite(playerTextureRight);
        playerSprite.setPosition(startX, startY);

        int playerWidth = (int) playerSprite.getWidth();
        int playerHeight = (int) playerSprite.getHeight();

        // Load walking animations
        walkAnimationLeft = createAnimation("playerWalk", 4);
        walkAnimationRight = createAnimation("playerWalkR", 4);

        position = new Position(startX, startY);

        this.hitBox = new HitBox(position, (int)(playerWidth * 0.8), playerHeight);
    }

    private Animation<TextureRegion> createAnimation(String baseFileName, int frameCount) {
        TextureRegion[] frames = new TextureRegion[frameCount];
        for (int i = 0; i < frameCount; i++) {
            frames[i] = new TextureRegion(new Texture(baseFileName + (i + 1) + ".png"));
        }
        // Adjust for desired speed
        float walkAnimationSpeed = 0.25f;
        return new Animation<>(walkAnimationSpeed, frames);
    }

    /**
     * Renders the player on the screen
     * Used in the GameScreen class
     * @param batch the spritebatch to render the player on
     */
    public void render(SpriteBatch batch) {
        playerSprite.draw(batch);
    }

    public void update(float delta) {
        elapsedTime += delta;
        gravity();
        checkPlayerCollisionObsticles();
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
        if (!commonLogic.isOnGround(hitBox) || velocityY > 0) {
            velocityY -= gravityForce;
            int newY = (int) (position.y() + velocityY);

            Position newPos = new Position(position.x(), newY);

            HitBox newHitBox = hitBox.moveHitBox(newPos);

            if (!commonLogic.collisionWithSuitcases(newHitBox)) {
                position = newPos;
                hitBox = newHitBox;
                playerSprite.setY(newY);

            } else {
                velocityY = 0;
                isJumping = false;
                return;
            }
        }

        if (isJumping && !aboveGround()) {
            velocityY = 0;
            return;
        }

        if (position.y() < GameScreen.getGroundHeight()) {
            position = new Position(position.x(), (int) (GameScreen.getGroundHeight()));
            playerSprite.setY(position.y());

            velocityY = 0;
            isJumping = false;

            hitBox = hitBox.moveHitBox(position);
        }
    }

    private boolean aboveGround() {
        if (position.y() > GameScreen.getGroundHeight()) {
            return true;
        }
        isJumping = false;
        return false;
    }

    @Override
    public void move(int deltaX) {

        if (deltaX != 0 && !isJumping) {
            lastDirection = deltaX > 0 ? 1 : -1;
            TextureRegion currentFrame = (lastDirection == 1)
                    ? walkAnimationRight.getKeyFrame(elapsedTime, true)
                    : walkAnimationLeft.getKeyFrame(elapsedTime, true);
            playerSprite.setRegion(currentFrame);
        } else {
            playerSprite.setRegion(lastDirection > 0 ? playerTextureRight : playerTextureLeft);
        }

        if (deltaX < 0 && position.x() <= GameScreen.getCameraX() - (GameScreen.getScreenWidth() / 2) - playerSprite.getWidth()) {
            deltaX = 0;
        }

        int newX = position.x() + deltaX * speed;
        Position newPos = new Position(newX, position.y());
        HitBox newHitBox =  hitBox.moveHitBox(newPos);

        if (checkIfInScreen(newPos)) {
            if (!commonLogic.collisionWithSuitcases(newHitBox)) {
                playerSprite.setX(newX);
                position = newPos;
                hitBox = newHitBox;
            }
            if(commonLogic.collisionWithCoin(newHitBox)) {
                GameScreen.getCoinList().removeIf(coin -> commonLogic.collision(coin.getHitBox(), newHitBox));
            }
        }
    }

    @Override
    public GameState getGameState() {return null;}

    @Override
    public GameState setGameState(GameState newState) {return null;}

    @Override
    public Position getPosition() {
        return position;
    }

    @Override
    public boolean isAlive() {return isAlive;}

    @Override
    public boolean isInvincible() {
        return invincibleUntil.compareTo(LocalDateTime.now()) ==
                -1;
    }

    @Override
    public int getLives() {return lives;}

    @Override
    public void loseLife() {
        lives --;
        System.out.println("one life lost");
        if (lives <= 0){
            isAlive = false;
            setGameState(GameState.GAME_OVER);
        }
    }

    /**
     * Checks if player collides with an Obsticle of type OldLady and/or ticket condctor.
     * If collision detected, one life is lost. If all three lives are lost, its GAMEOVER.
     */
    public void checkPlayerCollisionObsticles(){
        if (commonLogic.collisionWithOldLadies(hitBox) && isInvincible() ){
            loseLife();
            invincibleUntil = LocalDateTime.now().plusSeconds(1);
        }
    }


    @Override
    public boolean isOnPlatformGround() { return commonLogic.isOnGround(hitBox);}

    @Override
    public boolean isLegalMove(Position pos) {
        HitBox movedHitBox = hitBox.moveHitBox(pos);
        return commonLogic.isInScreen(movedHitBox);
    }

    private boolean checkIfInScreen(Position pos) { return pos.x() >= 0 && pos.x() + playerSprite.getWidth() <= GameScreen.WORLD_WIDTH; }

    @Override
    public String toString() {
        return "HitBox [pos=" + getPosition() + ", hitBox=" + hitBox + " leftBoundary=" + hitBox.leftBoundary() + " rightBoundary=" + hitBox.rightBoundary() + " TopBoundary=" + hitBox.topBoundary() + " BottomBoundary=" + hitBox.bottomBoundary() + "]";
    }
}
