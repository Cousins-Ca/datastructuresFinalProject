package game.element;

import game.util.Sprite;
import game.util.Texture;

import java.util.Map;

public class Crab extends Enemy {

    private Sprite sprite;
    private float mov;
    private float movX;
    private float bound;
    private int counter;

    public Crab(float x, float y, float sizeX, float sizeY, float mov, float bound, int counter, Map<String, Texture> textures) {
        super(x, y, sizeX, sizeY);
        this.mov = mov;
        movX = 0;
        this.bound = bound;
        this.counter = counter;
        sprite = new Sprite(textures.get("crab"), super.createSpriteMesh());
    } // Crab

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
        movX = (float) (Math.sin(mov * counter / bound) / bound);
        super.setX(getX() + movX);
        if (sprite.getMesh() != null) {
            sprite.getMesh().cleanup();
        }
        sprite.updateMesh(createSpriteMesh());
    } // update

    public int getDamage() {
        return 1;
    } // getDamage

} // Crab
