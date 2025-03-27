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

        int lastX = (int) GameScreen.getScreenWidth();
        int minDistance = 700;
        int minDistanceToSuitCase = 300;
        Random random = new Random();

        int attempts = 0;

        for (int i = 0; i < count; i++) {
            boolean addedTicketInspector = false;

            while (!addedTicketInspector && attempts < 100) {
                attempts++;
                int newX = lastX + minDistance + random.nextInt(1500);
                int y = (int) GameScreen.getGroundHight();
                int distance = random.nextInt(300, 1000);
                Position position = new Position(newX, y);
                TicketInspector ticketInspector = new TicketInspector(position, distance, random.nextInt(1,3));

                boolean validPosition = true;

                for (Suitcase suitcase : GameScreen.getSuitcaseList()) {
                    int distanceToSuitcase = Math.abs(newX - suitcase.getPosition().x());
                    int ticketInspectorMostLeftPoint = newX - distance;

                    if (distanceToSuitcase < minDistanceToSuitCase && ticketInspectorMostLeftPoint < suitcase.getPosition().x()) {
                        validPosition = false;
                        break;
                    }
                }

                if (validPosition) {
                    generateTicketInspector.add(ticketInspector);
                    minDistance = distance + ticketInspector.getWidth();

                    lastX = newX;
                    addedTicketInspector = true;
                }
            }
            attempts = 0;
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
