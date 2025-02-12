package inf112.skeleton.model;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import inf112.skeleton.view.GameScreen;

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
        float newX = x + deltaX * speed;
        float newY = y + deltaY * speed;

        // Sjekk om spilleren er innenfor skjermen
        if (checkIfInScreen(newX, newY) && !ground.checkCollision(newX, newY, 50, 50)) {
            this.x = newX;
            this.y = newY;
        }

    }
    // Metode for å sjekke om spilleren er innenfor skjermens grenser
    public boolean checkIfInScreen(float newX, float newY) {
        //float screenWidth = gameScreen.getScreenWidth();
        //float screenHeight = gameScreen.getScreenHeight();
        //TODO: gjør høyde og bredde ikke hardkoda
        return newX >= 0 && newX + 50 <= 800 && newY >= 0 && newY + 50 <= 600;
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

