package game.element;

import game.util.Texture;

import java.util.Map;

public class MovingBox extends Box {
    
    public enum MovementType {
        SINUSOIDX,
        SINUSOIDY,
        SINUSOIDU,
        SINUSOIDD,
        CIRCULAR;
    }
    
    private float mov;
    private float movX;
    private float movY;
    private MovementType movType;
    private float center;
    private float bound;
    private int counter;

    public MovingBox(float x, float y, float sizeX, float sizeY, float bound, int startAt,
            MovementType movType, float center, float mov, Map<String, Texture> textures) {
        super(x, y, sizeX, sizeY, textures);
        this.mov = mov;
        //this.movY = movY;
        this.movX = 0;
        this.movY = 0;
        this.movType = movType;
        this.center = center;
        this.bound = bound;
        counter = startAt;
    } // MovingBox
    
    @Override
    public void update() {
        counter++;
        System.out.println(counter);
        switch (movType) {
            case SINUSOIDU -> {
                movX = (float) (Math.sin(mov * counter / bound) / bound);
                setX(getX() + movX);
                movY = (float) (Math.sin(mov * counter / bound) / bound);
                setY(getY() + movY);
            }
            case SINUSOIDD -> {
                movX = (float) (Math.sin(mov * counter / bound) / bound);
                setX(getX() + movX);
                movY = -1 * (float) (Math.sin(mov * counter / bound) / bound);
                setY(getY() + movY);
            }
            case SINUSOIDX -> {
                movX = (float) (Math.sin(mov * counter / bound) / bound);
                setX(getX() + movX);
            }
            case SINUSOIDY -> {
                movY = (float) (Math.sin(mov * counter / bound) / bound);
                setY(getY() + movY);
            }
            case CIRCULAR -> {
                
            }
        }
        if (getSprite().getMesh() != null) {
            getSprite().getMesh().cleanup();
        }
        getSprite().updateMesh(createSpriteMesh());
    } // update
    
    @Override
    public float getForceX() {
        return movX;
    } // getForceX
    
    @Override
    public float getForceY() {
        return movY;
    } // getForceY
    
} // MovingBox