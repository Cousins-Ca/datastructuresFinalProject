package game.element;

import game.util.Sprite;
import game.util.Texture;

import java.util.Map;

public class Mouse extends Enemy {
    
    private Sprite sprite;
    
    public Mouse(float x, float y, float sizeX, float sizeY, Map<String, Texture> textures) {
        super(x, y, sizeX, sizeY);
        sprite = new Sprite(textures.get("mouse"), super.createSpriteMesh());
        createSpriteMesh();
    } // Mouse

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
    } // update

    public int getDamage() {
        return 1;
    } // getDamage
    
} // Mouse