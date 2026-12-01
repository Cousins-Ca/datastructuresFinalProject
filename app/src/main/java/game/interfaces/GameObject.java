package game.interfaces;

import game.util.Sprite;
import game.util.Scene;

public interface GameObject {
    
    float getX();
    
    float getY();
    
    float getSizeX();
    
    float getSizeY();
    
    void handleCollision(Scene scene, float x, float y, boolean moved);
    
    void handleTouch(Scene scene, float x, float y);
    
    Sprite getSprite();
    
    void cleanup();
    
    void update();
    
    float getForceY();
    
    float getForceX();
    
    float getPlayerX();
    
    float getPlayerY();
    
    boolean getHitWall();
    
    boolean getHitFloor();
    
    boolean getHitCeil();
    
    boolean getGrounded();
    
    boolean getMoved();
    
    boolean isEnemy();
    
} // Collidable