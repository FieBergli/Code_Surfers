package view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import model.obstacle.OldLady;
import model.obstacle.Suitcase;
import model.obstacle.TicketInspector;
import model.power_ups.Coin;
import model.power_ups.JumpingShoes;
import model.Player;

import java.util.List;

public class Render {
    private final Texture oldLadyPicture;
    private final Texture coinPicture;
    private final Texture ticketInspectorPicture;
    private final Texture ticketInspectorPaidPicture;
    private final Texture suitcasePicture;
    private final Texture jumpingShoesPicture;
    private final Texture heart;

    private final ShapeRenderer shapeRenderer = new ShapeRenderer();

    public Render() {
        oldLadyPicture = new Texture(Gdx.files.internal("oldlady.png"));
        coinPicture = new Texture(Gdx.files.internal("coin.png"));
        ticketInspectorPicture = new Texture(Gdx.files.internal("ticketInspector.png"));
        ticketInspectorPaidPicture = new Texture(Gdx.files.internal("ticketInspectorPaid.png"));
        suitcasePicture = new Texture(Gdx.files.internal("suitcase.png"));
        jumpingShoesPicture = new Texture("shoes.png");
        heart = new Texture("hjerte.png");

    }

    /**
     * Renders all OldLady objects currently in the game world
     * Moves each old lady after rendering
     * 
     * @param batch the spritebatch to render the OldLadies on
     */
    public void renderOldLady(SpriteBatch batch) {
        List<OldLady> oldLadyList = GameScreen.getOldLadyList();
        for (OldLady oldLady : oldLadyList) {
            batch.draw(oldLadyPicture, oldLady.getPosition().x(), oldLady.getPosition().y(), oldLady.getWidth(),
                    oldLady.getHeight());
            oldLady.move();
        }
    }

    /**
     * Renders all coins currently available in the game world
     * 
     * @param batch the spritebatch to render the coins on
     */
    public void renderCoin(SpriteBatch batch) {
        List<Coin> coinList = GameScreen.getCoinList();
        for (Coin coin : coinList) {
            batch.draw(coinPicture, coin.getPosition().x(), coin.getPosition().y(), coin.getWidth(), coin.getHeight());
        }
    }

    /**
     * Renders all TicketInspector objects currently in the game world
     * 
     * @param batch the spritebatch to render the TicketInspectors to the screen
     */
    public void renderTicketInspector(SpriteBatch batch, Player player) {
        List<TicketInspector> ticketInspectorList = GameScreen.getTicketInspectorList();
        for (TicketInspector ticketInspector : ticketInspectorList) {
            if (player.getHasRecentlyPaid()){
                batch.draw(ticketInspectorPaidPicture, ticketInspector.getPosition().x(), ticketInspector.getPosition().y(),
                        ticketInspector.getWidth(), ticketInspector.getHeight());
            }
            else {
                batch.draw(ticketInspectorPicture, ticketInspector.getPosition().x(), ticketInspector.getPosition().y(),
                        ticketInspector.getWidth(), ticketInspector.getHeight());
            }
        }
    }

    /**
     * Renders all Suitcases currently in the game world
     * 
     * @param batch the spritebatch for drawing on the screen
     */
    public void renderSuitcase(SpriteBatch batch) {
        List<Suitcase> suitcaseList = GameScreen.getSuitcaseList();
        for (Suitcase suitcase : suitcaseList) {
            batch.draw(suitcasePicture, suitcase.getPosition().x(), suitcase.getPosition().y(), suitcase.getWidth(),
                    suitcase.getHeight());
        }

    }

    /**
     * Renders all unused JumpingShoes power-ups
     * If a pair has been picked up, a timer bar activates the power-up on the
     * player
     * 
     * @param batch  the spritebatch for drawing on the screen
     *
     * @param player the player receiving the jumping shoes effect
     */
    public void renderJumpingShoes(SpriteBatch batch, Player player) {
        for (JumpingShoes shoes : GameScreen.getJumpingShoesList()) {
            if (!shoes.areShoesUsed()) {
                batch.draw(jumpingShoesPicture, shoes.getPosition().x(), shoes.getPosition().y(), shoes.getWidth(),
                        shoes.getHeight());
            } else {
                if (shoes.activatePowerUps(GameScreen.getPlayer())) {
                    drawTimerBar(batch, shoes.getProgressForTimer());
                    player.setJumpShoesActive(true);
                } else {
                    player.setJumpShoesActive(false);
                }
            }
        }
    }

    /**
     * Renders heart icons representing the player's remaining lives.
     * Hearts are aligned to the top-right corner of the screen.
     *
     * @param batch  the spritebatch for drawing on the screen
     * @param camera the camera used to correctly align UI elements on the screen
     * @param player the player whose life count is displayed
     */
    public void renderHearts(SpriteBatch batch, OrthographicCamera camera, Player player) {
        int playerLives = player.getLives();

        for (int i = 0; i < playerLives; i++) {
            float heartSize = 40f;
            float padding = 10f;
            float x = camera.position.x + camera.viewportWidth / 2 - (heartSize + padding) * (i + 1);
            float y = camera.position.y + camera.viewportHeight / 2 - heartSize - padding;
            batch.draw(heart, x, y, heartSize, heartSize);
        }
    }

    private void drawTimerBar(SpriteBatch batch, float progress) {
        batch.end();
        float totalWidth = 200;
        float barHeight = 20;
        float x = 20;
        float y = Gdx.graphics.getHeight() - (float) 80;

        Color color;
        if (progress > 0.7f) {
            color = Color.GREEN;
        } else if (progress > 0.2f) {
            color = Color.YELLOW;
        } else {
            color = Color.RED;
        }

        shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
        shapeRenderer.setColor(color);
        shapeRenderer.rect(x, y, totalWidth * progress, barHeight);
        shapeRenderer.end();
        batch.begin();
    }
}
