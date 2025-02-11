package inf112.skeleton.model;

/**
 * Denne klassen holder spillerens posisjon og har en move() metode for å flytte den
 */
public class Player {
    private float x, y;
    private final float speed = 200; //dette er piksler per sekund

    public Player(float startX, float startY){
        this.x = startX;
        this.y = startY;
    }

    public void move(float deltaX, float deltaY, float deltaTime){
        this.x = deltaX * speed * deltaTime;
        this.y = deltaY * speed * deltaTime;

    }

    public float getX() {
        return x;
    }

    public float getY(){
        return y;
    }

}

