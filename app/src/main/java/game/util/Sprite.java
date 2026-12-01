package game.util;

import org.lwjgl.opengl.GL46;

public class Sprite {
    
    private Texture texture;
    private Mesh mesh;
    
    public Sprite(Texture texture, Mesh mesh) {
        this.texture = texture;
        this.mesh = mesh;
    } // Sprite
    
    public Texture getTexture() {
        return texture;
    } // getTexture

    public void updateMesh(Mesh mesh) {
        this.mesh = mesh;
    } // addMesh
    
    public Mesh getMesh() {
        return mesh;
    } // getMeshes 

    public void cleanup() {
        mesh.cleanup();
        texture.cleanup();
    } // cleanup
    
} // Sprite

