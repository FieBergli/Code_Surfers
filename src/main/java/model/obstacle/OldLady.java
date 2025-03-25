package model.obstacle;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import model.Position;
import view.GameScreen;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class OldLady implements Obstacle {
    private Position startPosition;
    private Position position;
    private int speed;
    private int direction = 1;

    private int distance;
    private int width = 150;
    private int height = 150;

    private Texture oldLadyPicture;

    public OldLady(Position startPos, int distance, int speed) {
        this.startPosition = startPos;
        this.position = new Position(startPos.x(), startPos.y());
        this.distance = distance;
        this.speed = speed;
        this.oldLadyPicture= new Texture(Gdx.files.internal("oldlady.png"));
    }

    @Override
    public Position getPosition() {
        return position;
    }

    @Override
    public int getWidth() {
        return width;
    }

    @Override
    public int getHeight() {
        return height;
    }

    @Override
    public void move() {
            position = new Position(position.x() + (speed * direction), position.y());

            if (position.x() >= startPosition.x() + distance || position.x() <= startPosition.x() || !checksIfInScreen(position) ) {
                direction *= -1;
            }
    }


    private boolean checksIfInScreen(Position pos) {
        return !(pos.x() + width < 0 || pos.x() + width > GameScreen.getWolrdWidth());
    }

    public static List<OldLady> generateOldLadies() {
        List<OldLady> oldLadies = new ArrayList<>();
        int lastX = (int) GameScreen.getScreenWidth();
        int minDistance = 700;
        Random rand = new Random();

        for (int i = 0; i < 10; i ++) {
            int x = lastX + rand.nextInt(minDistance, lastX);
            int y = (int) GameScreen.getGroundHight();
            Position position = new Position(x, y);
            int distance = rand.nextInt(300, 800);
            OldLady oldLady = new OldLady(position, distance, rand.nextInt(1,3));
            oldLadies.add(oldLady);
            minDistance = distance;
            lastX = x;
        }

        return oldLadies;
    }


    public void render(SpriteBatch batch) {
        batch.draw(oldLadyPicture, position.x(), position.y(), width, height);
    }


}
