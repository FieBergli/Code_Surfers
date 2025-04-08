package model;

public class HitBox {

    private final Position pos;
    private final int width;
    private final int height;

    public HitBox(Position pos, int width, int height) {
        this.pos = pos;
        this.width = width;
        this.height = height;
    }

    /**
     * calculates the left boundary given width and the current position
     * @return the left boundary of the object
     */
    public int leftBoundary() {
        return pos.x();
    }

    /**
     * calculates the right boundary given width and the current position
     * @return the right boundary of the object
     */
    public int rightBoundary() {
        return pos.x() + (width);
    }

    /**
     * calculates the top boundary given height and the current position
     * @return the top boundary of the object
     */
    public int topBoundary() {
        return pos.y() + height;
    }

    /**
     * calculates the bottom boundary given height and the current position
     * @return the bottom boundary of the object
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

    @Override
    public int hashCode() {
        int result = pos != null ? pos.hashCode() : 0;
        result = 31 * result + width;
        result = 31 * result + height;
        return result;
    }
}
