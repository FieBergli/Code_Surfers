package model.obstacle;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import model.Position;
import view.GameScreen;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SuitcaseFactory implements Factory<Suitcase> {
    private List<Suitcase> suitcaseList;
    private final Texture suitcasePicture;

    public SuitcaseFactory() {
        this.suitcasePicture = new Texture(Gdx.files.internal("suitcase.png"));
    }


    @Override
    public List<Suitcase> getObstaclesList() {
        return suitcaseList;
    }

    @Override
    public List<Suitcase> generateObstacleList(int count) {
        List<Suitcase> generateSuitcaseList = new ArrayList<>();
        int lastX = 800;
        int minDistance = 300;
        Random random = new Random();

        for (int i = 0; i < count; i ++) {
            int x = lastX + minDistance + random.nextInt(1000);
            int y = (int) GameScreen.getGroundHight();
            generateSuitcaseList.add(new Suitcase(new Position(x, y)));
            lastX = x;
        }

        suitcaseList = generateSuitcaseList;

        return generateSuitcaseList;
    }

    @Override
    public void render(SpriteBatch batch) {
        for (Suitcase suitcase : suitcaseList) {
            batch.draw(suitcasePicture, suitcase.getPosition().x(), suitcase.getPosition().y(), suitcase.getWidth(), suitcase.getHeight());
        }
    }
}
