package model.obstacle;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import model.CommonLogic;
import model.HitBox;
import model.Position;
import view.GameScreen;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class TicketInspectorFactory implements Factory<TicketInspector> {
    private List<TicketInspector> ticketInspectorList;

    @Override
    public List<TicketInspector> generateItemsList(int count) {
        List<TicketInspector> generateTicketInspector = new ArrayList<>();
        CommonLogic commonLogic = new CommonLogic();

        int lastX = 300;
        int minDistance = 200;
        Random random = new Random();

        for (int i = 0; i < count; i++) {
            int x = lastX + minDistance + random.nextInt(1000);
            int y = (int) GameScreen.getGroundHight();
            Position position = new Position(x, y);
            TicketInspector ticketInspector = new TicketInspector(position);
            HitBox ticketInspectorHitBox = new HitBox(position, ticketInspector.getWidth(), ticketInspector.getHeight());

            boolean isOverlapping = false;

            for (Suitcase suitcase : GameScreen.getSuitcaseList()) {
                if (commonLogic.collision(ticketInspectorHitBox, suitcase.getHitBox())) {
                    isOverlapping = true;
                    break;
                }
                if (commonLogic.collisionWithCoin(ticketInspectorHitBox)){
                    isOverlapping = true;
                    break;
                }
            }
            if (!isOverlapping) {
                generateTicketInspector.add(ticketInspector);
                lastX = x;
            }
            else {
                i--;
            }
        }

        ticketInspectorList = generateTicketInspector;
        return generateTicketInspector;

    }

    @Override
    public void render(SpriteBatch batch) {
        Texture ticketInspectorPicture = new Texture(Gdx.files.internal("obligator.png"));
        for (TicketInspector ticketInspector : ticketInspectorList) {
            batch.draw(ticketInspectorPicture, ticketInspector.getPosition().x(), ticketInspector.getPosition().y(), ticketInspector.getWidth(), ticketInspector.getHeight());
            ticketInspector.move();
        }
    }
}
