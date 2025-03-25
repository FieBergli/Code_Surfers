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
    private List<OldLady> oldLadyList = new ArrayList<>();
    private Texture oldLadyPicture;

    public OldLadyFactory(int count) {
        generateObstacleList(count);
        this.oldLadyPicture = new Texture(Gdx.files.internal("oldlady.png"));
    }

    @Override
    public List<OldLady> getObstaclesList() {
        return oldLadyList;
    }

    @Override
    public void generateObstacleList(int count) {
        int lastX = (int) GameScreen.getScreenWidth();
        int minDistance = 700;
        Random rand = new Random();

        for (int i = 0; i < count; i++) {
            int x = lastX + rand.nextInt(minDistance, lastX);
            int y = (int) GameScreen.getGroundHight();
            Position position = new Position(x, y);
            int distance = rand.nextInt(300, 800);
            OldLady oldLady = new OldLady(position, distance, rand.nextInt(1, 3));
            oldLadyList.add(oldLady);
            minDistance = distance;
            lastX = x;
        }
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