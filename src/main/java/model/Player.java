package model;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import controller.ControllablePlayerModel;
import model.power_ups.Coin;
import model.power_ups.JumpingShoes;
import view.GameScreen;
import controller.GenerateSounds;
import view.ViewablePlayerModel;

import java.time.LocalDateTime;

/**
 * This class holds the players position and has the methods to move() and jump()
 */
public class Player implements ViewablePlayerModel, ControllablePlayerModel, LifeHandler {
    private static final int SPEED = 7; // pixels

    private final Sprite playerSprite;
    private final Texture playerTextureLeft;
    private final Texture playerTextureRight;

    private final Animation<TextureRegion> walkAnimationLeft;
    private final Animation<TextureRegion> walkAnimationRight;

    private final Animation<TextureRegion> jumpShoesWalkLeft;
    private final Animation<TextureRegion> jumpShoesWalkRight;
    private final Texture jumpShoesTextureLeft;
    private final Texture jumpShoesTextureRight;

    private boolean jumpShoesActive = false;




    private final Texture heart;


    private float elapsedTime = 0;

    private int lastDirection = 1;// 1 for right, -1 for left

    private float velocityY = 0;
    boolean isJumping = false;
    private int jumpStrength = resetJumpStrength();
    private static final float GRAVITY_FORCE = 0.5f;

    private final CommonLogic commonLogic = new CommonLogic();
    private final GenerateSounds generateSounds = new GenerateSounds();
    private HitBox hitBox;
    private Position position;

    private int lives;
    private boolean isAlive;
    private LocalDateTime invincibleUntil = LocalDateTime.now();
    private LocalDateTime ticketCooldownUntil = LocalDateTime.now();
    private boolean hasRecentlyPaid = false;

    public Player(int startX, int startY) {
        this.playerTextureLeft = new Texture("touristLeft.png");
        this.playerTextureRight = new Texture("touristRight.png");
        this.jumpShoesTextureLeft = new Texture("playerWalkJumpShoes/jumpShoesTouristL.png");
        this.jumpShoesTextureRight = new Texture("playerWalkJumpShoes/jumpShoesTouristR.png");



        playerSprite = new Sprite(playerTextureRight);
        playerSprite.setPosition(startX, startY);

        int playerWidth = (int) playerSprite.getWidth();
        int playerHeight = (int) playerSprite.getHeight();

        walkAnimationLeft = createAnimation("playerWalk");
        walkAnimationRight = createAnimation("playerWalkR");

        this.jumpShoesWalkLeft = createAnimation("playerWalkJumpShoes/jumpShoesPlayerL");
        this.jumpShoesWalkRight = createAnimation("playerWalkJumpShoes/jumpShoesPlayerR");

        position = new Position(startX, startY);

        this.hitBox = new HitBox(position, (int) (playerWidth * 0.9) , playerHeight);

        this.lives = 3;
        this.isAlive = true;
        this.heart = new Texture("hjerte.png");
    }

    private Animation<TextureRegion> createAnimation(String baseFileName) {
        TextureRegion[] frames = new TextureRegion[4];
        for (int i = 0; i < 4; i++) {
            frames[i] = new TextureRegion(new Texture(baseFileName + (i + 1) + ".png"));
        }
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
        checkPlayerCollisionObstacles();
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

        jumpShoesTextureLeft.dispose();
        jumpShoesTextureRight.dispose();
        for (TextureRegion frame : jumpShoesWalkLeft.getKeyFrames()) {
            frame.getTexture().dispose();
        }
        for (TextureRegion frame : jumpShoesWalkRight.getKeyFrames()) {
            frame.getTexture().dispose();
        }

    }

    @Override
    public boolean jump() {
        if (!isJumping) {
            velocityY = jumpStrength;
            isJumping = true;
            return true;
        }
        return false;
    }

    private void gravity() {
        if (!commonLogic.isOnGround(hitBox) || velocityY > 0) {
            velocityY -= GRAVITY_FORCE;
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

//        if (deltaX != 0 && !isJumping) {
//            lastDirection = deltaX > 0 ? 1 : -1;
//            TextureRegion currentFrame = (lastDirection == 1)
//                    ? walkAnimationRight.getKeyFrame(elapsedTime, true)
//                    : walkAnimationLeft.getKeyFrame(elapsedTime, true);
//            playerSprite.setRegion(currentFrame);
//        } else {
//            playerSprite.setRegion(lastDirection > 0 ? playerTextureRight : playerTextureLeft);
//        }

        if (deltaX != 0 && !isJumping) {
            lastDirection = deltaX > 0 ? 1 : -1;
            TextureRegion currentFrame;

            if (jumpShoesActive) {
                currentFrame = (lastDirection == 1)
                        ? jumpShoesWalkRight.getKeyFrame(elapsedTime, true)
                        : jumpShoesWalkLeft.getKeyFrame(elapsedTime, true);
            } else {
                currentFrame = (lastDirection == 1)
                        ? walkAnimationRight.getKeyFrame(elapsedTime, true)
                        : walkAnimationLeft.getKeyFrame(elapsedTime, true);
            }

            playerSprite.setRegion(currentFrame);
        } else {
            if (jumpShoesActive) {
                playerSprite.setRegion(lastDirection > 0 ? jumpShoesTextureRight : jumpShoesTextureLeft);
            } else {
                playerSprite.setRegion(lastDirection > 0 ? playerTextureRight : playerTextureLeft);
            }
        }

        if (deltaX < 0 && position.x() <= GameScreen.getCameraX() - (GameScreen.getScreenWidth() / 2) - playerSprite.getWidth()) {
            deltaX = 0;
        }

        int newX = position.x() + deltaX * SPEED;
        Position newPos = new Position(newX, position.y());
        HitBox newHitBox =  hitBox.moveHitBox(newPos);

        if (checkIfInScreen(newPos)) {
            if (!commonLogic.collisionWithSuitcases(newHitBox)) {
                playerSprite.setX(newX);
                position = newPos;
                hitBox = newHitBox;
            }
            if(commonLogic.collisionWithCoin(newHitBox)) {
                generateSounds.collectCoinSound();
                GameScreen.getCoinList().removeIf(coin -> commonLogic.collision(coin.getHitBox(), newHitBox));
            }
            if(commonLogic.collisionWithJumpingShoes(this)) {
                GameScreen.getCoinList().removeIf(coin -> commonLogic.collision(coin.getHitBox(), newHitBox));
            }
        }
    }

    @Override
    public Position getPosition() {
        return position;
    }

    @Override
    public boolean isAlive() {return isAlive;}

    @Override
    public boolean isInvincible() {
        return invincibleUntil.compareTo(LocalDateTime.now()) == -1;
    }

    @Override
    public int getLives() {return lives;}

    @Override
    public void loseLife() {
        lives --;
        generateSounds.looseLifeSound();
        if (lives <= 0){
            isAlive = false;
            generateSounds.gameOverSound();
        }
    }

    @Override
    public boolean isLegalMove(Position pos) {
        HitBox movedHitBox = hitBox.moveHitBox(pos);
        return commonLogic.isInScreen(movedHitBox);
    }

    /**
     * Checks if player collides with an Obstacle of type OldLady and/or ticket inspector.
     * If collision detected, one life is lost. If all three lives are lost, its GAME_OVER.
     */
    public void checkPlayerCollisionObstacles(){
        if (commonLogic.collisionWithOldLadies(hitBox) && isInvincible()  ){
            loseLife();
            invincibleUntil = LocalDateTime.now().plusSeconds(1);
        }
        if (commonLogic.collisionWithTicketInspector(hitBox)) {
            if (LocalDateTime.now().isAfter(ticketCooldownUntil)){
                hasRecentlyPaid = false;}
            if  (!hasRecentlyPaid){
                    if (!Coin.payTicket())
                        loseLife();
                    hasRecentlyPaid = true;
                    ticketCooldownUntil = LocalDateTime.now().plusSeconds(2);

            }
        }
    }

    /**
     * Gets the HitBox of the player
     * @return HitBox of the player
     */
    public HitBox getHitBox() {return hitBox;}

    /**
     * A method to set the jumpStrength used with the jumping-shoes powerUp
     *
     * @param jumpStrength the strength of the jump
     */
    public void setJumpStrength(int jumpStrength) {this.jumpStrength = jumpStrength;}

    /**
     * A method to set the jumpStrength back to normal
     * @return int the original jumpStrength
     */
    public int resetJumpStrength(){
        jumpStrength = (int) GameScreen.getScreenHeight()/40;
        return jumpStrength;
    }

    private boolean checkIfInScreen(Position pos) {
        return pos.x() >= 0 && pos.x() + playerSprite.getWidth() <= GameScreen.WORLD_WIDTH;
    }

    /**
     * sets the jumpShoes to be either active or not
     * @param active if shoes are active true else false
     */
    public void setJumpShoesActive(boolean active) {
        this.jumpShoesActive = active;
    }

}
