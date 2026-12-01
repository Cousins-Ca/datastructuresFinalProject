package game.element;

import game.util.Scene;
import game.interfaces.GameObject;
import game.util.Mesh;

public abstract class Enemy implements GameObject {

    private float x;
    private float y;
    private float sizeX;
    private float sizeY;
    private float playerY;
    private float playerX;
    private boolean cleared;
    private int cooldown;

    public Enemy(float x, float y, float sizeX, float sizeY) {
        this.x = x;
        this.y = y;
        this.sizeX = sizeX;
        this.sizeY = sizeY;
        playerY = 0;
        playerX = 0;
        cleared = false;
        cooldown = 0;
    } // Enemy

    @Override
    public void handleCollision(Scene scene, float x, float y, boolean moved) {
        if (cooldown == 0) {
            if (scene.getPlayer().attacking()) {
                playerY = scene.getPlayer().intendedYPos(Player.Boost.ENEMY, 0);
                hit(true, scene);
            } else if (!scene.getPlayer().isInvincible() && !isCleared()) {
                scene.getPlayer().hit(getDamage());
                hit(false, scene);
                playerY = scene.getPlayer().intendedYPos(Player.Boost.HIT, 0);
            }
            playerX = x;
            playerY = y;
        } else {
            playerX = x;
            playerY = y;
        }
    } // handleCollision

    @Override
    public void handleTouch(Scene scene, float x, float y) {
        handleCollision(scene, x, y, false);
    }
    
    abstract int getDamage();

    void hit(boolean b, Scene scene) {
        if (!cleared && b) {
            scene.decreaseNumEnemies();
        }
        cleared = b;
        cooldown = 10;
    } // hit

    boolean isCleared() {
        return cleared;
    } // isCleared

    int getCooldown() {
        return cooldown;
    } // getCooldown

    void decreaseCooldown() {
        cooldown--;
    } // decreaseCooldown

    @Override
    public float getPlayerY() {
        return playerY;
    } // getPlayerY

    @Override
    public float getPlayerX() {
        return playerX;
    } // getPlayerX
    
    @Override
    public float getX() {
        return x;
    } // getX

    @Override
    public float getY() {
        return y;
    } // getY

    @Override
    public float getSizeX() {
        return sizeX;
    } // getSizeX
    
    @Override
    public float getSizeY() {
        return sizeY;
    } // getSizeX
            
    void setX(float x) {
        this.x = x;
    } // setX
    
    void setY(float y) {
        this.y = y;
    } // setY
    
    void setPlayerX(float x) {
        playerX = x;
    } // setPlayerX
    
    void setPlayerY(float y) {
        playerY = y;
    } // setPlayerY

    @Override
    public boolean getHitWall() {
        return false;
    } // getHitWall

    @Override
    public boolean getHitFloor() {
        return false;
    } // getHitFloor

    @Override
    public boolean getHitCeil() {
        return false;
    } // getHitCeil

    @Override
    public boolean getGrounded() {
        return false;
    } // getGrounded

    @Override
    public boolean getMoved() {
        return false;
    } // getMoved

    @Override
    public float getForceX() {
        return 0;
    } // getForceX

    @Override
    public float getForceY() {
        return 0;
    } // getForceY
    
    @Override
    public boolean isEnemy() {
        return true;
    } // isEnemy

    protected Mesh createSpriteMesh() {
        float[] positions = new float[]{
            x - sizeX, y + sizeY, 0f,
            x - sizeX, y - sizeY, 0f,
            x + sizeX, y - sizeY, 0f,
            x + sizeX, y + sizeY, 0f};
        float[] texture = new float[]{
            1f, 0f, 0f,
            1f, 1f, 0f,
            0f, 1f, 0f,
            0f, 0f, 0f,};
        int[] indices = new int[]{
            0, 1, 3, 3, 1, 2,};
        Mesh mesh = new Mesh(positions, texture, indices);
        return mesh;
    } // createSpriteMesh
    
} // Enemy
