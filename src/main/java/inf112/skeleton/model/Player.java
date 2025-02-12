package inf112.skeleton.model;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;

/**
 * Denne klassen holder spillerens posisjon og har en move() metode for å flytte den
 */
public class Player {
    private float x, y;
    private final float speed = 5; //dette er piksler per sekund
    private Color color;

    public Player(float startX, float startY){
        this.x = startX;
        this.y = startY;
        this.color = Color.WHITE;
    }

    public void move(float deltaX, float deltaY, Ground ground){
        if (!ground.checkCollision(x + deltaX, y + deltaY, 50, 50)) {
        this.x += deltaX * speed;
        this.y += deltaY * speed;
        }

    }

    public void render(ShapeRenderer shapeRenderer) {
        shapeRenderer.setColor(color); // Sett spilleren sin farge før tegning
        shapeRenderer.rect(x, y, 50, 50); // Tegn spilleren
    }

    public float getX() {
        return x;
    }

    public float getY(){
        return y;
    }

    public void setColor(Color color) {
        this.color = color; // Funksjon for å sette fargen
    }

}

