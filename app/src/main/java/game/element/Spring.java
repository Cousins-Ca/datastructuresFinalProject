package game.element;

import game.util.Sprite;
import game.util.Mesh;
import game.util.Scene;
import game.interfaces.GameObject;
import game.util.Texture;

import java.util.Map;

public class Spring implements GameObject {

    private float x;
    private float y;
    private float sizeX;
    private float sizeY;
    private Sprite sprite;
    private float movementX = 0f;
    private float movementY = 0f;
    private float playerX = 0f;
    private float playerY = 0f;
    private boolean hitWall = false;
    private boolean hitCeil = false;
    private boolean hitFloor = false;
    private boolean grounded = false;
    private boolean moved = false;

    public Spring(float x, float y, float sizeX, float sizeY, Map<String, Texture> textures) {
        this.x = x;
        this.y = y;
        this.sizeX = sizeX;
        this.sizeY = sizeY;
        sprite = new Sprite(textures.get("spring"), createSpriteMesh());
    } // Spring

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
    } // getSizeY

    @Override
    public void handleCollision(Scene scene, float x, float y, boolean moved) {
        playerX = x;
        playerY = scene.getPlayer().intendedYPos(Player.Boost.SPRING, 0);
    } // handleCollision

    @Override
    public void handleTouch(Scene scene, float x, float y) { 
        handleCollision(scene, x, y, false);
    } // handleTouch

    @Override
    public float getPlayerX() {
        return playerX;
    } // getPlayerX

    @Override
    public float getPlayerY() {
        return playerY;
    } // getPlayerY

    @Override
    public boolean getHitWall() {
        boolean save = hitWall;
        hitWall = false;
        return save;
    } // getHitWall
    
    @Override
    public boolean getHitFloor() {
        boolean save = hitFloor;
        hitFloor = false;
        return save;
    } // getHitFloor
    
    @Override
    public boolean getHitCeil() {
        boolean save = hitCeil;
        hitCeil = false;
        return save;
    } // getHitCeil
    
    @Override
    public boolean getGrounded() {
        boolean save = grounded;
        grounded = false;
        return save;
    } // getGrounded
    
    @Override
    public boolean getMoved() {
        boolean save = moved;
        moved = false;
        return moved;
    } // getMoved
    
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
    } // update

    @Override
    public float getForceX() {
        return movementX;
    } // getForceX

    @Override
    public float getForceY() {
        return movementY;
    } // getForceY

    @Override
    public boolean isEnemy() {
        return false;
    } // isEnemy
    
    protected void setX(float f) {
        x = f;
    } // setX

    protected void setY(float f) {
        y = f;
    } // setY

    private Mesh createSpriteMesh() {
        float[] positions = new float[]{
            x - sizeX, y + sizeY, 0f,
            x - sizeX, y - sizeY, 0f,
            x + sizeX, y - sizeY, 0f,
            x + sizeX, y + sizeY, 0f,};
        float[] texture = new float[]{
            0f, 0f, 0f,
            0f, 1f, 0f,
            1f, 1f, 0f,
            1f, 0f, 0f,};
        int[] indices = new int[]{
            0, 1, 3, 3, 1, 2,};
        Mesh mesh = new Mesh(positions, texture, indices);
        return mesh;
    } // createSpriteMesh

} // Spring
