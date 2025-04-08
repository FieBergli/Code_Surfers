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

    @Override
    public List<TicketInspector> generateItemsList(int count) {
        List<TicketInspector> generateTicketInspector = new ArrayList<>();
        CommonLogic commonLogic = new CommonLogic();

        int lastX = 300;
        int minDistance = 700;
        Random random = new Random();

        for (int i = 0; i < count; i++) {
            int x = lastX + minDistance + random.nextInt(1000);
            int y = (int) GameScreen.getGroundHight();
            Position position = new Position(x, y);
            TicketInspector ticketInspector = new TicketInspector(position);
            HitBox ticketInspectorHitBox = new HitBox(position, ticketInspector.getWidth(), ticketInspector.getHeight());

            boolean validPosition = true;

            for (Suitcase suitcase : GameScreen.getSuitcaseList()) {
                if (commonLogic.collision(ticketInspectorHitBox, suitcase.getHitBox())) {
                    validPosition = false;
                    break;
                }
            }

            if (commonLogic.collisionWithCoin(ticketInspectorHitBox)){
                validPosition = false;
            }

//            if (!commonLogic.isInScreen(ticketInspectorHitBox)) {
//                validPosition = false;
//            }

            if (validPosition) {
                generateTicketInspector.add(ticketInspector);
                lastX = x;
            }
            else {
                i--;
            }
        }
        return generateTicketInspector;

    }

    @Override
    public void render(SpriteBatch batch) {
        Texture ticketInspectorPicture = new Texture(Gdx.files.internal("obligator.png"));
        for (TicketInspector ticketInspector : GameScreen.getTicketInspectorList()) {
            batch.draw(ticketInspectorPicture, ticketInspector.getPosition().x(), ticketInspector.getPosition().y(), ticketInspector.getWidth(), ticketInspector.getHeight());
            ticketInspector.move();
        }
    }
}
