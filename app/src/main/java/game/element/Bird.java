package game.element;

import game.util.Sprite;
import game.util.Scene;
import game.util.Texture;

import java.util.Map;

public class Bird extends Enemy {
    
    private Sprite sprite;
    
    public Bird(float x, float y, float sizeX, float sizeY, Map<String, Texture> textures) {
        super(x, y, sizeX, sizeY);
        sprite = new Sprite(textures.get("bird"), super.createSpriteMesh());
    } // Bird
    
    public void handleCollision(Scene scene, float x, float y, boolean moved) {
        if (super.getCooldown() == 0) {
            if (scene.getPlayer().attacking()) {
                super.setPlayerY(scene.getPlayer().intendedYPos(Player.Boost.ENEMY, 0));
                hit(true, scene);
            } else if (!scene.getPlayer().isInvincible() && !isCleared()) {
                scene.getPlayer().hit(getDamage());
                hit(false, scene);
                super.setPlayerY(scene.getPlayer().intendedYPos(Player.Boost.HIT, 0));
            }
            super.setPlayerX(x);
            super.setPlayerY(y);
        } else {
            super.setPlayerX(x);
            super.setPlayerY(y);
        }
    } // handleCollision    

    public void hit(boolean b, Scene scene) {
        if (!super.isCleared() && b) {
            scene.dequeueBird();
        }
        super.hit(b, scene);
    } // hit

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