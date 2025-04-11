package model;

import model.obstacle.OldLadyFactory;
import model.obstacle.SuitcaseFactory;
import model.obstacle.TicketInspectorFactory;
import model.power_ups.CoinFactory;
import model.power_ups.JumpingShoesFactory;
import view.GameScreen;

public class GenerateGameObjects {

    private final SuitcaseFactory suitcaseFactory;
    private final CoinFactory coinFactory;
    private final JumpingShoesFactory jumpingShoesFactory;
    private final TicketInspectorFactory ticketInspectorFactory;
    private final OldLadyFactory oldLadyFactory;

    public GenerateGameObjects() {
        suitcaseFactory = new SuitcaseFactory();
        coinFactory = new CoinFactory();
        jumpingShoesFactory = new JumpingShoesFactory();
        ticketInspectorFactory = new TicketInspectorFactory();
        oldLadyFactory = new OldLadyFactory();
    }

    public void initiateGameObjects() {
        GameScreen.setSuitcaseList(suitcaseFactory.generateItemsList(20));
        GameScreen.setCoinList(coinFactory.generateItemsList(20));

        GameScreen.setGroundHeight(GameScreen.getRoofHeight());

        GameScreen.setCoinList(coinFactory.generateItemsList(20));
        GameScreen.setGroundHeight(GameScreen.resetGroundHeight());

        GameScreen.setJumpingShoesList(jumpingShoesFactory.generateItemsList(2));

        GameScreen.setTicketInspectorList(ticketInspectorFactory.generateItemsList(10));
        GameScreen.setOldLadyList(oldLadyFactory.generateItemsList(10));
    }
}
