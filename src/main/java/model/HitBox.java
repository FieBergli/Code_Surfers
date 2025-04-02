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
        return pos.x();
    }

    /**
     * calculates the right boundry given width and the current position
     * @return the right boundry of the object
     */
    public int rightBoundary() {
        return pos.x() + (width);
    }

    /**
     * calculates the top boundry given height and the current position
     * @return the top boundry of the object
     */
    public int topBoundary() {
        return pos.y() + height;
    }

    /**
     * calculates the bottom boundry given height and the current position
     * @return the bottom boundry of the object
     */
    public int bottomBoundary() {
        return pos.y();
    }

    /**
     * Updates the hitBox if an object gets a new position
     * @param newPos is the new position of the object
     */
    public HitBox moveHitBox(Position newPos) {
        return new HitBox(newPos, width, height);
    }


    @Override
    public String toString() {
        return "HitBox [pos=" + pos + ", width=" + width + ", height=" + height + "]";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        HitBox other = (HitBox) obj;
        return pos.equals(other.pos) && width == other.width && height == other.height;
    }
}
