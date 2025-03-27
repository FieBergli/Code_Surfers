package model;

public class HitBox {

    private Position pos;
    private int width, height;

    public HitBox(Position pos, int width, int height) {
        this.pos = pos;
        this.width = width;
        this.height = height;
    }

    /**
     * calculates the left boundry given width and the current position
     * @return the left boundry of the object
     */
    public int leftBoundary() {
        return pos.x() - (width/2);
    }

    /**
     * calculates the right boundry given width and the current position
     * @return the right boundry of the object
     */
    public int rightBoundary() {
        return pos.x() + (width/2);
    }

    /**
     * calculates the top boundry given height and the current position
     * @return the top boundry of the object
     */
    public int topBoundary() {
        return pos.y() + (height/2);
    }

    /**
     * calculates the bottom boundry given height and the current position
     * @return the bottom boundry of the object
     */
    public int bottomBoundary() {
        return pos.y() - (height/2);
    }

    /**
     * Updates the hitBox if an object gets a new position
     * @param newPos is the new position of the object
     */
    public void updateHitBox(Position newPos) {
        this.pos = newPos;
    }



}
