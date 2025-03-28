package model.obstacle;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import model.Position;
import view.GameScreen;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class TicketInspectorFactory implements Factory<TicketInspector> {
    private List<TicketInspector> ticketInspectorList;

    @Override
    public List<TicketInspector> getItemsList() {
        return ticketInspectorList;
    }

    @Override
    public List<TicketInspector> generateItemsList(int count) {
        List<TicketInspector> generateTicketInspector = new ArrayList<>();

        int lastX = 800;
        int minDistance = 300;
        Random random = new Random();

        for (int i = 0; i < count; i ++) {
            int x = lastX + minDistance + random.nextInt(1000);
            int y = (int) GameScreen.getGroundHight();
            generateTicketInspector.add(new TicketInspector(new Position(x, y)));
            lastX = x;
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
