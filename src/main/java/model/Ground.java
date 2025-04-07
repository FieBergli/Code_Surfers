package model;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Ground {
    private final int x;
    private final int y;
    private final int width;
    private final int height;
    private final Texture texture;


    public Ground(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.texture = new Texture("ground.png");
    }

    public int getHeight() {
        return height;
    }

    public int getWidth() {
        return width;
    }

    /**
     * Renders the ground
     * @param batch the spritebatch to render the ground on
     */
    public void render(SpriteBatch batch) {
        batch.begin();
        batch.draw(texture, x, y, width, height);
        batch.end();
    }

   public void dispose(){
        texture.dispose();
    }
}
