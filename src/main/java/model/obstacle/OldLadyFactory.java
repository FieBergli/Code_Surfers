package model.obstacle;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import model.Position;
import view.GameScreen;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class OldLadyFactory implements Factory<OldLady> {
    private List<OldLady> oldLadyList;
    private final Texture oldLadyPicture;

    public OldLadyFactory() {
        this.oldLadyPicture = new Texture(Gdx.files.internal("oldlady.png"));
    }

    @Override
    public List<OldLady> getObstaclesList() {
        return oldLadyList;
    }

    @Override
    public List<OldLady> generateObstacleList(int count) {
        List<OldLady> generateOldLadyList = new ArrayList<>();

        int lastX = (int) GameScreen.getScreenWidth();
        int minDistance = 700;
        int minDistanceToSuitCase = 300;
        Random random = new Random();

        for (int i = 0; i < count; i++) {
            boolean addedOldLady = false;
            int attempts = 0;

            while (!addedOldLady && attempts < 100) {
                int newX = lastX + minDistance + random.nextInt(1500);
                int y = (int) GameScreen.getGroundHight();
                int distance = random.nextInt(300, 1000);
                Position position = new Position(newX, y);
                OldLady oldLady = new OldLady(position, distance, random.nextInt(1, 3));

                boolean validPosition = true;

                // Debugging: Print current newX
                System.out.println("Trying to place OldLady at x: " + newX);

                for (Suitcase suitcase : GameScreen.getSuitcaseList()) {
                    int distanceToSuitcase = Math.abs(newX - suitcase.getPosition().x());
                    int oldLadyLeftMostPoint = newX - distance;

                    if (distanceToSuitcase < minDistanceToSuitCase && oldLadyLeftMostPoint < suitcase.getPosition().x()) {
                        validPosition = false;
                        break;
                    }
                }

                if (validPosition) {
                    generateOldLadyList.add(oldLady);
                    minDistance = distance + oldLady.getWidth();

                    lastX = newX;
                    addedOldLady = true;
                }

                attempts++;
            }
        }

        oldLadyList = generateOldLadyList;
        return generateOldLadyList;
    }

    @Override
    public void render(SpriteBatch batch) {
        List<OldLady> oldLadyList = GameScreen.getOldLadyList();
        for (OldLady oldLady : oldLadyList) {
            batch.draw(oldLadyPicture, oldLady.getPosition().x(), oldLady.getPosition().y(), oldLady.getWidth(), oldLady.getHeight());
            oldLady.move();
        }
    }
}