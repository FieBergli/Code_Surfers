package inf112.skeleton.model;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

public class Ground {
    private int x, y, width, height;
    private Texture texture;


    public Ground(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.texture = new Texture("ground.png");
    }

    public boolean checkCollision(float playerX, float playerY, float playerWidth, float playerHeight) {
        // Sjekker om spilleren er i kontakt med bakken
        return playerX < x + width && playerX + playerWidth > x &&
                playerY < y + height && playerY + playerHeight > y;
    }

    public int getHeight() {
        return height;
    }

    public int getWidth() {
        return width;
    }

    public void render(SpriteBatch batch) {
        batch.begin();
        batch.draw(texture, x, y, width, height);
        batch.end();
    }

   public void dispose(){
        texture.dispose();
    }
}
