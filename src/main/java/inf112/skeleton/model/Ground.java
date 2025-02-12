package inf112.skeleton.model;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

public class Ground {
    private float x, y, width, height;
    private Color color;


    public Ground(float x, float y, float width, float height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.color = Color.GREEN;
    }

    public boolean checkCollision(float playerX, float playerY, float playerWidth, float playerHeight) {
        // Sjekker om spilleren er i kontakt med bakken
        return playerX < x + width && playerX + playerWidth > x &&
                playerY < y + height && playerY + playerHeight > y;
    }

    public void render(ShapeRenderer shapeRenderer) {
        shapeRenderer.setColor(color); // Sett bakken sin farge før tegning
        shapeRenderer.rect(x, y, width, height); // Tegn bakken
    }

    public void setColor(Color color) {
        this.color = color; // Funksjon for å sette fargen
    }
}
