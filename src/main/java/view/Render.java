package view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import model.CommonLogic;
import model.obstacle.OldLady;
import model.obstacle.Suitcase;
import model.obstacle.TicketInspector;
import model.powerUps.Coin;
import model.powerUps.JumpingShoes;

import java.util.List;

public class Render {
    private final Texture oldLadyPicture;
    private final Texture coinPicture;
    private final Texture ticketInspectorPicture;
    private final Texture suitcasePicture;
    private final Texture jumpingShoesPicture;

    private final ShapeRenderer shapeRenderer = new ShapeRenderer();

    private CommonLogic logic = new CommonLogic();

    public Render() {
        oldLadyPicture = new Texture(Gdx.files.internal("oldlady.png"));
        coinPicture = new Texture(Gdx.files.internal("coin.png"));
        ticketInspectorPicture = new Texture(Gdx.files.internal("ticket_inspector.png"));
        suitcasePicture = new Texture(Gdx.files.internal("suitcase.png"));
        jumpingShoesPicture = new Texture("shoes.png");
    }

    public void renderOldLady(SpriteBatch batch) {
        List<OldLady> oldLadyList = GameScreen.getOldLadyList();
        for (OldLady oldLady : oldLadyList) {
            batch.draw(oldLadyPicture, oldLady.getPosition().x(), oldLady.getPosition().y(), oldLady.getWidth(), oldLady.getHeight());
            oldLady.move();
        }
    }

    public void renderCoin(SpriteBatch batch) {
        List<Coin> coinList = GameScreen.getCoinList();
        for (Coin coin : coinList) {
            batch.draw(coinPicture, coin.getPosition().x(), coin.getPosition().y(), coin.getWidth(), coin.getHeight());
        }
    }


    public void renderTicketInspector(SpriteBatch batch) {
        List<TicketInspector> ticketInspectorList = GameScreen.getTicketInspectorList();
        for (TicketInspector ticketInspector : ticketInspectorList) {
            batch.draw(ticketInspectorPicture, ticketInspector.getPosition().x(), ticketInspector.getPosition().y(), ticketInspector.getWidth(), ticketInspector.getHeight());
        }
    }

    public void renderSuitcase(SpriteBatch batch) {
        List<Suitcase> suitcaseList = GameScreen.getSuitcaseList();
        for (Suitcase suitcase : suitcaseList) {
            batch.draw(suitcasePicture, suitcase.getPosition().x(), suitcase.getPosition().y(), suitcase.getWidth(), suitcase.getHeight());
        }

    }

    public void renderJumpingShoes(SpriteBatch batch) {
        for (JumpingShoes shoes : GameScreen.getJumpingShoesList()) {
            if (!shoes.areShoesActive()) {
                batch.draw(jumpingShoesPicture, shoes.getPosition().x(), shoes.getPosition().y(), shoes.getWidth(), shoes.getHeight());
            } else {
                if (shoes.activatePowerUps(GameScreen.getPlayer())) {
                    drawTimerBar(batch, shoes.getProgressForTimer());
                }
            }
        }

    }

    private void drawTimerBar(SpriteBatch batch, float progress) {
        batch.end();


        float totalWidth = 200;
        float barHeight = 20;
        float x = 20;
        float y = Gdx.graphics.getHeight() - 80;

        // Choose a color based on the remaining time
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
