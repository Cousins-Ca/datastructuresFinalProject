package game.element;

import game.util.Mesh;
import game.util.Sprite;
import game.util.TextHandler;
import game.util.Texture;
import java.util.List;
import java.util.Map;

public class DisplayBox {
    
    private float x;
    private float y;
    private float sizeX;
    private float sizeY;
    private Sprite sprite;
    private List<Sprite> text;
    private float textSize;
    private String sequence;
    
    public DisplayBox(float x, float y, float sizeX, float sizeY, Map<String, Texture> textures, String sequence, float textSize) {
        this.x = x;
        this.y = y;
        this.sizeX = sizeX;
        this.sizeY = sizeY;
        sprite = new Sprite(textures.get("menuBox"), createSpriteMesh());
        this.textSize = textSize;
        text = TextHandler.genText(sequence, textures.get("font"), x, y, sizeX, sizeY, textSize);
        this.sequence = sequence;
    } // DisplayBox
    
    public float getX() {
        return x;
    } // getX

    public float getY() {
        return y;
    } // getY
    
    public float getSizeX() {
        return sizeX;
    } // getSizeX
    
    public float getSizeY() {
        return sizeY;
    } // getSizeY
    
    public Sprite getSprite() {
        return sprite;
    } // getSprite 
    
    public List<Sprite> getText() {
        return text;
    } // getText
    
    public void cleanup() {
        sprite.cleanup();
        for (Sprite s : text) {
            s.cleanup();
        }  
    } // cleanup
    
    public void update(float x, float y, String sequence, Map<String, Texture> textures) {
        this.x = x;
        this.y = y;
        if (sprite.getMesh() != null) {
            sprite.getMesh().cleanup();
        }
        sprite.updateMesh(createSpriteMesh());
        for (Sprite s : text) {
            s.getMesh().cleanup();
        }
        text = TextHandler.genText(sequence, textures.get("font"), x, y, sizeX, sizeY, textSize);
    } // update
    
    public void update(float x, float y, Map<String, Texture> textures) {
        this.x = x;
        this.y = y;
        if (sprite.getMesh() != null) {
            sprite.getMesh().cleanup();
        }
        sprite.updateMesh(createSpriteMesh());
        for (Sprite s : text) {
            s.getMesh().cleanup();
        }
        text = TextHandler.genText(sequence, textures.get("font"), x, y, sizeX, sizeY, textSize);
    } // update
    
    private Mesh createSpriteMesh() {
        float[] positions = new float[]{
            x - sizeX, y + sizeY, 0f,
            x - sizeX, y - sizeY, 0f,
            x + sizeX, y - sizeY, 0f,
            x + sizeX, y + sizeY, 0f,};
        float[] texture = new float[]{
            0, 0, 0,
            0, 1, 0,
            1, 1, 0,
            1, 0, 0};
        int[] indices = new int[]{
            0, 1, 3, 3, 1, 2,};
        Mesh mesh = new Mesh(positions, texture, indices);
        return mesh;
    } // createSpriteMesh
    
} // DisplayBox