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
    private final Random random;

    public SuitcaseFactory() {
        random = new Random();
    }

    @Override
    public List<Suitcase> generateItemsList(int count) {
        List<Suitcase> generateSuitcaseList = new ArrayList<>();
        int lastX = 800;
        int minDistance = 300;

        for (int i = 0; i < count; i ++) {
            int x = lastX + minDistance + random.nextInt(1000);
            int y = (int) GameScreen.getGroundHeight();
            generateSuitcaseList.add(new Suitcase(new Position(x, y)));
            lastX = x;
        }

        return generateSuitcaseList;
    }
}
