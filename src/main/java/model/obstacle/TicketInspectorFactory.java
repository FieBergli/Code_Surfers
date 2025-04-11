package model.obstacle;

import model.CommonLogic;
import model.HitBox;
import model.Position;
import model.power_ups.Coin;
import view.GameScreen;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class TicketInspectorFactory implements Factory<TicketInspector> {
    private final CommonLogic commonLogic;
    private final Random random;

    public TicketInspectorFactory() {
        this.random = new Random();
        this.commonLogic = new CommonLogic();
    }

    @Override
    public List<TicketInspector> generateItemsList(int count) {
        List<TicketInspector> generateTicketInspector = new ArrayList<>();
        int lastX = 1000;
        int minDistance = 1000;
        int attempts = 0;

        for (int i = 0; i < count; i++) {
            boolean addedTicketInspector = false;
            while (attempts < 100 && !addedTicketInspector) {
                attempts++;
                int x = lastX + minDistance + random.nextInt(1000);
                int y = (int) GameScreen.getGroundHeight();
                Position position = new Position(x, y);
                TicketInspector ticketInspector = new TicketInspector(position);
                HitBox ticketInspectorHitBox = new HitBox(position, ticketInspector.getWidth(), ticketInspector.getHeight());

                boolean validPosition = commonLogic.isInScreen(ticketInspectorHitBox);

                if (validPosition) {
                    for (Suitcase suitcase : GameScreen.getSuitcaseList()) {
                        if (commonLogic.collision(ticketInspectorHitBox, suitcase.getHitBox())) {
                            validPosition = false;
                            break;
                        }
                    }
                }
                if (validPosition) {
                    for (Coin coin : GameScreen.getCoinList()) {
                        if (commonLogic.collision(ticketInspectorHitBox, coin.getHitBox())) {
                            validPosition = false;
                            break;
                        }
                    }
                }

                if (validPosition) {
                    generateTicketInspector.add(ticketInspector);
                    lastX = x;
                    addedTicketInspector = true;
                }
            }

            lastX = lastX + minDistance;
            attempts = 0;
        }
        return generateTicketInspector;
    }
}
