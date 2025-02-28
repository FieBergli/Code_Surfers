package inf112.skeleton.model;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

public class Ground {
    private float x, y, width, height;


    public Ground(float x, float y, float width, float height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public boolean checkCollision(float playerX, float playerY, float playerWidth, float playerHeight) {
        // Sjekker om spilleren er i kontakt med bakken
        return playerX < x + width && playerX + playerWidth > x &&
                playerY < y + height && playerY + playerHeight > y;
    }


    public float getY() {return y;}
    public float getHeight(){return height;}
}
