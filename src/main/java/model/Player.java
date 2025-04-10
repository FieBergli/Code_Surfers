package model;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.backends.lwjgl3.audio.Mp3;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Animation;
import com.badlogic.gdx.graphics.g2d.Sprite;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import controller.ControllablePlayerModel;
import model.powerUps.Coin;
import view.GameScreen;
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
    private final Texture heart;
    private float elapsedTime = 0;

    private int lastDirection = 1;// 1 for right, -1 for left

    // variables for jumping:
    private float velocityY = 0;
    public static boolean isJumping = false;
    private int jumpStrength = resetJumpStrength();
    private static final float GRAVITY_FORCE = 0.5f;

    private final CommonLogic commonLogic = new CommonLogic();
    private HitBox hitBox;
    private Position position;

    private int lives;
    private boolean isAlive;
    private final float heartSize = 40f;
    private final float padding = 10f;
    private LocalDateTime invincibleUntil = LocalDateTime.now();
    private LocalDateTime ticketCooldownUntil = LocalDateTime.now();
    private boolean hasRecentlyPaid = false;

    private final Sound looseLifeSound = Gdx.audio.newSound(Gdx.files.internal("falled-sound-effect-278635.mp3"));

    private final Sound gameOverSound = Gdx.audio.newSound(Gdx.files.internal("violin-lose-5-185126.mp3"));

    public Player(int startX, int startY) {
        this.playerTextureLeft = new Texture("touristLeft.png");
        this.playerTextureRight = new Texture("touristRight.png");

        playerSprite = new Sprite(playerTextureRight);
        playerSprite.setPosition(startX, startY);

        int playerWidth = (int) playerSprite.getWidth();
        int playerHeight = (int) playerSprite.getHeight();

        // Load walking animations
        walkAnimationLeft = createAnimation("playerWalk");
        walkAnimationRight = createAnimation("playerWalkR");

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

    public void renderHearts(SpriteBatch batch, OrthographicCamera camera){
        int playerLives = getLives();

        for (int i = 0; i<playerLives; i++){
            float x = camera.position.x + camera.viewportWidth / 2 - (heartSize + padding) * (i + 1);
            float y = camera.position.y + camera.viewportHeight / 2 - heartSize - padding;
            batch.draw(heart, x, y, heartSize, heartSize);
        }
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
                GameScreen.getCoinList().removeIf(coin -> commonLogic.collision(coin.getHitBox(), newHitBox));
            }
            if(commonLogic.collisionWithJumpingShoes(this)) {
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


    public boolean isInvincible() {
        return invincibleUntil.compareTo(LocalDateTime.now()) == -1;
    }

    @Override
    public int getLives() {return lives;}


    public void loseLife() {
        lives --;
        looseLifeSound.play();
        System.out.println("one life lost");
        if (lives <= 0){
            isAlive = false;
            gameOverSound.play();
        }
    }

    /**
     * Checks if player collides with an Obsticle of type OldLady and/or ticket inspector.
     * If collision detected, one life is lost. If all three lives are lost, its GAMEOVER.
     */
    public void checkPlayerCollisionObsticles(){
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
     * gets the hitbox of the player
     * @return HitBox of the player
     */
    public HitBox getHitBox() {return hitBox;}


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

    /**
     * A method to set the jumpstrength used with the jumping-shoes powerup
     * @param jumpStrength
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

    /**
     * A method to now if the player is currently in the air
     * @return true if player is jumping
     */
    public boolean isJumping(){
        return isJumping;
    }
}
