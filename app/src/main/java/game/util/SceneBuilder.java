package game.util;

import game.element.*;

import org.lwjgl.glfw.GLFW;

import java.util.Map;

public class SceneBuilder {

    private final static float SMALL = 0.15f;
    private final static float MEDIUMS = 0.25f;
    private final static float MEDIUM = 0.3f;
    private final static float LARGE = 0.45f;
    
    public static Scene buildScene(String sceneName, Window window, boolean godmode, SaveManager sm, Map<String, Texture> textures) {
        float[] defPos = new float[]{
            0f, 0f, 0f,
            0f, 0f, 0f,
            0f, 0f, 0f,
            0f, 0f, 0f};
        float[] defTex = new float[]{
            0f, 0f, 0f,
            0f, 0f, 0f,
            0f, 0f, 0f,
            0f, 0f, 0f};
        int[] defInd = new int[]{
            0, 1, 3, 3, 1, 2,};
        Mesh defMesh = new Mesh(defPos, defTex, defInd);
        if (sceneName.equals("testLevel")) {
            float[] bounds = new float[]{-60, 25, -7, 30};
            Scene scene = new Scene(window.getWidth(), window.getHeight(), true, 0f, -2f, bounds, godmode);
            scene.addObject(new Box(-15f, -4f, 30f, 1f, textures));
            scene.addObject(new Box(4f, 2f, 1f, 1f, textures));
            scene.addObject(new Box(10f, 2f, 1f, 2f, textures));
            scene.addObject(new Box(-10f, -3f, 0.5f, 0.35f, textures));
            scene.addObject(new Box(-11f, -3f, 0.5f, 0.2f, textures));
            scene.addObject(new Box(-12f, -3f, 0.5f, 0.3f, textures));
            scene.addObject(new Box(-13f, -3f, 0.5f, 0.4f, textures));
            scene.addObject(new Box(-14f, -3f, 0.5f, 0.5f, textures));
            scene.addObject(new Box(-15f, -3f, 0.5f, 0.6f, textures));
            scene.addObject(new Box(-16f, -3f, 0.5f, 0.7f, textures));
            scene.addObject(new Box(1f, -3f, 2.5f, 1f, textures));
            scene.addObject(new Box(-1f, 2f, 0.5f, 0.8f, textures));
            scene.addObject(new Box(-4f, 1f, 0.5f, 0.1f, textures));
            scene.addObject(new Box(4f, 8f, 1f, 1f, textures));
            scene.addObject(new Box(6f, 8f, 1f, 1f, textures));
            scene.addObject(new Box(8f, 12f, 1f, 1f, textures));
            scene.addObject(new Box(10f, 16f, 1f, 1f, textures));
            scene.addObject(new Box(12f, 20f, 1f, 1f, textures));
            scene.addObject(new MovingBox(-25f, -3f, 1f, 1f, 10f, 0, MovingBox.MovementType.SINUSOIDX, -30f, 0.3f, textures));
            scene.addObject(new MovingBox(-35f, -3f, 1f, 1f, 10f, 0, MovingBox.MovementType.SINUSOIDY, -30f, 0.3f, textures));
            scene.addObject(new MovingBox(-30f, -3f, 1f, 1f, 10f, 0, MovingBox.MovementType.SINUSOIDU, -30f, 0.3f, textures));
            scene.addObject(new MovingBox(-40f, -3f, 1f, 1f, 10f, 0, MovingBox.MovementType.SINUSOIDD, -30f, -0.3f, textures));
            scene.addObject(new MovingBox(-20f, 3f, 0.6f, 0.1f, 10f, 0, MovingBox.MovementType.SINUSOIDX, -30f, 0.1f, textures));
            scene.addObject(new Box(-22f, 3f, 1f, 1f, textures));
            scene.addObject(new Spring(-22f, 4.2f, 0.5f, 0.2f, textures));
            scene.addObject(new Spring(12f, 21.2f, 0.5f, 0.2f, textures));
            scene.addObject(new Mouse(5f, -2.7f, 0.5f, 0.3f, textures));
            scene.addObject(new Bird(-5f, 5f, 0.5f, 0.5f, textures));
            scene.enqueueBird(new Bird(-7f, 5f, 0.5f, 0.5f, textures));
            scene.enqueueBird(new Bird(-9f, 5f, 0.5f, 0.5f, textures));
            scene.enqueueBird(new Bird(-11f, 5f, 0.5f, 0.5f, textures));
            scene.enqueueBird(new Bird(-13f, 5f, 0.5f, 0.5f, textures));
            scene.addObject(new Bat(15f, 0f, 0.5f, 0.5f, textures));
            scene.addObject(new Whale(18f, -4f, 0.5f, 0.5f, 0.3f, 10f, 0, textures));
            scene.addObject(new Crab(-8f, -2.7f, 0.5f, 0.3f, 0.5f, 10f, 0, textures));
            scene.addMenuBox(new MenuBox(10, 0, 2, 1, MenuBox.Behavior.CLOSE, textures, "", "close", LARGE), 0);
            scene.addMenuBox(new MenuBox(10, 0, 2, 1, MenuBox.Behavior.LOAD, textures, "testLevel", "reset", LARGE), 0);
            scene.addMenuBox(new MenuBox(10, 0, 2, 1, MenuBox.Behavior.POP, textures, "", "exit", LARGE), 0);
            scene.addDisplayBox(new DisplayBox(10, 0, 1, 0.5f, textures, "time: ", SMALL));
            scene.addDisplayBox(new DisplayBox(10, 0, 1, 0.5f, textures, "health: ", SMALL));
            scene.addDisplayBox(new DisplayBox(10, 0, 1, 0.5f, textures, "x: ", SMALL));
            scene.addDisplayBox(new DisplayBox(10, 0, 1, 0.5f, textures, "y: ", SMALL));
            scene.addDisplayBox(new DisplayBox(10, 0, 1, 0.5f, textures, "hspd: ", SMALL));
            scene.addDisplayBox(new DisplayBox(10, 0, 1, 0.5f, textures, "vspd: ", SMALL));
            scene.addDisplayBox(new DisplayBox(10, 0, 1, 0.5f, textures, "gear: ", SMALL));
            scene.addDisplayBox(new DisplayBox(10, 0, 1, 0.5f, textures, "", SMALL));
            scene.addDisplayBox(new DisplayBox(10, 0, 1, 0.5f, textures, "enemies: ", SMALL));
            float[] positions = new float[]{
                -60f, 4f, 0f,
                -60f, -4f, 0f,
                15f, -4f, 0f,
                15f, 4f, 0f,};
            float[] texture = new float[]{
                0f, 1f, 0f,
                0f, 0f, 0f,
                1f, 0f, 0f,
                1f, 1f, 0f,};
            int[] indices = new int[]{
                0, 1, 3, 3, 1, 2,};
            Mesh mesh = new Mesh(positions, texture, indices);
            scene.addSprite("background", new Sprite(textures.get("background"), mesh));
            scene.addSprite("player", new Sprite(textures.get("kila"), defMesh));
            scene.addSprite("cursor", new Sprite(textures.get("cursor"), defMesh));
            return scene;
        } else if (sceneName.equals("topMenu")) {
            Scene scene = new Scene(window.getWidth(), window.getHeight(), false);
            scene.addMenuBox(new MenuBox(3, 2.5f, 2, 1, MenuBox.Behavior.PUSH, textures, "levelSelect", "level select", MEDIUM), 0);
            scene.addMenuBox(new MenuBox(3, 0f, 2, 1, MenuBox.Behavior.PUSH, textures, "optionsMenu", "options", MEDIUM), 0);
            scene.addMenuBox(new MenuBox(3, -2.5f, 2, 1, MenuBox.Behavior.POP, textures, "", "close game", MEDIUM), 0);
            float[] positions = new float[]{
                -60f, 4f, 0f,
                -60f, -4f, 0f,
                15f, -4f, 0f,
                15f, 4f, 0f,};
            float[] texture = new float[]{
                0f, 1f, 0f,
                0f, 0f, 0f,
                1f, 0f, 0f,
                1f, 1f, 0f,};
            int[] indices = new int[]{
                0, 1, 3, 3, 1, 2,};
            Mesh mesh = new Mesh(positions, texture, indices);
            scene.addSprite("background", new Sprite(textures.get("background"), defMesh));
            scene.getSprites().get("background").updateMesh(mesh);
            scene.addSprite("cursor", new Sprite(textures.get("cursor"), defMesh));
            return scene;
        } else if (sceneName.equals("optionsMenu")) {
            Scene scene = new Scene(window.getWidth(), window.getHeight(), false);
            scene.addMenuBox(new MenuBox(4, 2.5f, 2, 1, MenuBox.Behavior.PUSH, textures, "controlMenu", "controls", MEDIUM), 0);
            scene.addMenuBox(new MenuBox(4, 0f, 2, 1, MenuBox.Behavior.UPDATE, textures, "godmode", "toggle godmode", MEDIUMS), 0);
            scene.addMenuBox(new MenuBox(4, -2.5f, 2, 1, MenuBox.Behavior.POP, textures, "", "return", LARGE), 0);
            float[] positions = new float[]{
                -60f, 4f, 0f,
                -60f, -4f, 0f,
                15f, -4f, 0f,
                15f, 4f, 0f,};
            float[] texture = new float[]{
                0f, 1f, 0f,
                0f, 0f, 0f,
                1f, 0f, 0f,
                1f, 1f, 0f,};
            int[] indices = new int[]{
                0, 1, 3, 3, 1, 2,};
            Mesh mesh = new Mesh(positions, texture, indices);
            scene.addSprite("background", new Sprite(textures.get("background"), defMesh));
            scene.getSprites().get("background").updateMesh(mesh);
            scene.addSprite("cursor", new Sprite(textures.get("cursor"), defMesh));
            return scene;
        } else if (sceneName.equals("levelSelect")) {
            Scene scene = new Scene(window.getWidth(), window.getHeight(), false);
            scene.addMenuBox(new MenuBox(0, 2.5f, 1, 1, MenuBox.Behavior.PUSH, textures, "testLevel", "test level", SMALL), 0);
            scene.addMenuBox(new MenuBox(0, -2.5f, 2, 1, MenuBox.Behavior.POP, textures, "", "return", LARGE), 0);
            float[] positions = new float[]{
                -60f, 4f, 0f,
                -60f, -4f, 0f,
                15f, -4f, 0f,
                15f, 4f, 0f,};
            float[] texture = new float[]{
                0f, 1f, 0f,
                0f, 0f, 0f,
                1f, 0f, 0f,
                1f, 1f, 0f,};
            int[] indices = new int[]{
                0, 1, 3, 3, 1, 2,};
            Mesh mesh = new Mesh(positions, texture, indices);
            scene.addSprite("background", new Sprite(textures.get("background"), defMesh));
            scene.getSprites().get("background").updateMesh(mesh);
            scene.addSprite("cursor", new Sprite(textures.get("cursor"), defMesh));
            return scene;
        } else if (sceneName.equals("controlMenu")) {
            Map<String, Integer> controls = sm.getControls();
            Scene scene = new Scene(window.getWidth(), window.getHeight(), false);
            scene.addMenuBox(new MenuBox(-2, 3f, 1.5f, 0.5f, MenuBox.Behavior.UPDATE, textures, "up", "up: " + Window.getKeyString(controls.get("up")), SMALL), 0);
            scene.addMenuBox(new MenuBox(-2, 1.5f, 1.5f, 0.5f, MenuBox.Behavior.UPDATE, textures, "down", "down: " + Window.getKeyString(controls.get("down")), SMALL), 0);
            scene.addMenuBox(new MenuBox(2, 3f, 1.5f, 0.5f, MenuBox.Behavior.UPDATE, textures, "left", "left: " + Window.getKeyString(controls.get("left")), SMALL), 1);
            scene.addMenuBox(new MenuBox(2, 1.5f, 1.5f, 0.5f, MenuBox.Behavior.UPDATE, textures, "right", "right: " + Window.getKeyString(controls.get("right")), SMALL), 1);
            scene.addMenuBox(new MenuBox(-2, 00f, 1.5f, 0.5f, MenuBox.Behavior.UPDATE, textures, "jump", "jump: " + Window.getKeyString(controls.get("jump")), SMALL), 0);
            scene.addMenuBox(new MenuBox(-2, -1.5f, 1.5f, 0.5f, MenuBox.Behavior.UPDATE, textures, "flow", "flow: " + Window.getKeyString(controls.get("flow")), SMALL), 0);
            scene.addMenuBox(new MenuBox(2, 0f, 1.5f, 0.5f, MenuBox.Behavior.UPDATE, textures, "attack", "attack: " + Window.getKeyString(controls.get("attack")), SMALL), 1);
            scene.addMenuBox(new MenuBox(2, -1.5f, 1.5f, 0.5f, MenuBox.Behavior.UPDATE, textures, "pause", "pause: " + Window.getKeyString(controls.get("pause")), SMALL), 1);
            scene.addMenuBox(new MenuBox(-2, -3f, 1.5f, 0.5f, MenuBox.Behavior.UPDATE, textures, "reset", "reset controls", SMALL), 0);
            scene.addMenuBox(new MenuBox(2, -3f, 1.5f, 0.5f, MenuBox.Behavior.POP, textures, "", "return", SMALL), 1);
            float[] positions = new float[]{
                -60f, 4f, 0f,
                -60f, -4f, 0f,
                15f, -4f, 0f,
                15f, 4f, 0f,};
            float[] texture = new float[]{
                0f, 1f, 0f,
                0f, 0f, 0f,
                1f, 0f, 0f,
                1f, 1f, 0f,};
            int[] indices = new int[]{
                0, 1, 3, 3, 1, 2,};
            Mesh mesh = new Mesh(positions, texture, indices);
            scene.addSprite("background", new Sprite(textures.get("background"), defMesh));
            scene.getSprites().get("background").updateMesh(mesh);
            scene.addSprite("cursor", new Sprite(textures.get("cursor"), defMesh));
            return scene;
        }
        return null;
    }

} // SceneBuilder
