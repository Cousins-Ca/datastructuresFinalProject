package game.element;

import game.util.Sprite;
import game.util.Texture;

import java.util.Map;

public class Whale extends Enemy {

    private Sprite sprite;
    private float mov;
    private float movY;
    private float bound;
    private int counter;

    public Whale(float x, float y, float sizeX, float sizeY, float mov, float bound, int counter, Map<String, Texture> textures) {
        super(x, y, sizeX, sizeY);
        this.mov = mov;
        movY = 0;
        this.bound = bound;
        this.counter = counter;
        sprite = new Sprite(textures.get("whale"), super.createSpriteMesh());
    } // Whale

    @Override
    public Sprite getSprite() {
        return sprite;
    } // getSprite

    @Override
    public void cleanup() {
        sprite.cleanup();
    } // cleanup

    @Override
    public void update() {
        if (super.getCooldown() > 0) {
            super.decreaseCooldown();
        }
        counter++;
        movY = (float) (Math.sin(mov * counter / bound) / bound);
        super.setY(getY() + movY);
        if (sprite.getMesh() != null) {
            sprite.getMesh().cleanup();
        }
        sprite.updateMesh(createSpriteMesh());
    } // update

    public int getDamage() {
        return 1;
    } // getDamage

} // Whale
