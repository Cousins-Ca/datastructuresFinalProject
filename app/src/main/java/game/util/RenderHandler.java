package game.util;

import game.interfaces.GameObject;
import game.element.DisplayBox;
import game.element.MenuBox;

import java.util.List;

import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL46;

public class RenderHandler {

    private ShaderProgram program;
    private Uniforms uniforms;
    
    public RenderHandler() {
        GL.createCapabilities();
        String vertexShader = "spriteVertex.vert";
        String fragmentShader = "spriteFragment.frag";
        program = new ShaderProgram(vertexShader, fragmentShader);
        createUniforms();
    } // RenderHandler

    private void createUniforms() {
        uniforms = new Uniforms(program.getProgram());
        uniforms.createUniform("ortho");
        uniforms.createUniform("txtSampler");
        uniforms.createUniform("view");
    } // createUniforms

    public void cleanup() {
        program.cleanup();
    } // cleanup

    public void render(Window window, Scene scene, GameHandler game) {
        GL46.glClear(GL46.GL_COLOR_BUFFER_BIT | GL46.GL_DEPTH_BUFFER_BIT);
        uniforms.setUniform("ortho", scene.getOrtho().getOrtho());
        uniforms.setUniform("txtSampler", 0);
        uniforms.setUniform("view", scene.getCamera().getViewMatrix());
        renderScene(scene, game);
    } // render

    private void renderScene(Scene scene, GameHandler game) {
        GL46.glEnable(GL46.GL_BLEND);
        GL46.glBlendFunc(GL46.GL_SRC_ALPHA, GL46.GL_ONE_MINUS_SRC_ALPHA);
        program.bind();
        // draws each sprite, taking their texture and binding it to the mesh for the sprite
        renderSprite(scene.getSprites().get("background"));
        for (GameObject o : scene.getObjects()) {
            renderSprite(o.getSprite());
        }
        if (scene.isLevel() && !scene.getTouchedGoal()) {
            renderSprite(scene.getSprites().get("player"));
        }
        for (DisplayBox db : scene.getDisplayBoxes()) {
            renderSprite(db.getSprite());
            for (Sprite s : db.getText()) {
                renderSprite(s);
            }
        } 
        if (game.getState().equals(GameHandler.GameState.MENU)) {
            for (List<MenuBox> lmb : scene.getMenuBoxes()) {
                for (MenuBox mb : lmb) {
                    renderSprite(mb.getSprite());
                    for (Sprite s : mb.getText()) {
                        renderSprite(s);
                    }
                }
            }
            renderSprite(scene.getSprites().get("cursor"));
        }
    } // renderScene

    private void renderSprite(Sprite sprite) {
        GL46.glActiveTexture(GL46.GL_TEXTURE0);
        sprite.getTexture().bind();
        GL46.glBindVertexArray(sprite.getMesh().getVao());
        GL46.glDrawElements(GL46.GL_TRIANGLES, sprite.getMesh().getNumVertices(), GL46.GL_UNSIGNED_INT, 0);
    } // renderSprite

} // RenderHandler                                                          
