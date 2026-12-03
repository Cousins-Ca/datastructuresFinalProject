package game.util;

import game.element.*;

import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;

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
        if (sceneName.equals("level1")) {
            String data = readFile(sceneName);
            Scene scene = buildScene(data, window, sm, textures, godmode);
            addLevelDisplay(scene, textures);
            return scene;
        } else if (sceneName.equals("level2")) {
            String data = readFile(sceneName);
            Scene scene = buildScene(data, window, sm, textures, godmode);
            addLevelDisplay(scene, textures);
            return scene;
        } else if (sceneName.equals("level3")) {
            String data = readFile(sceneName);
            Scene scene = buildScene(data, window, sm, textures, godmode);
            addLevelDisplay(scene, textures);
            return scene;
        } else if (sceneName.equals("topMenu")) {
            Scene scene = new Scene(window.getWidth(), window.getHeight());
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
            Scene scene = new Scene(window.getWidth(), window.getHeight());
            scene.addMenuBox(new MenuBox(-4, 2.5f, 2, 1, MenuBox.Behavior.PUSH, textures, "statsMenu", "stats menu", MEDIUM), 0);
            scene.addMenuBox(new MenuBox(4, 2.5f, 2, 1, MenuBox.Behavior.PUSH, textures, "controlMenu", "controls", MEDIUM), 1);
            scene.addMenuBox(new MenuBox(4, 0f, 2, 1, MenuBox.Behavior.UPDATE, textures, "godmode", "toggle godmode", MEDIUMS), 1);
            scene.addMenuBox(new MenuBox(4, -2.5f, 2, 1, MenuBox.Behavior.POP, textures, "", "return", LARGE), 1);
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
            Scene scene = new Scene(window.getWidth(), window.getHeight());
            scene.addMenuBox(new MenuBox(-2.5f, 2.5f, 1, 1, MenuBox.Behavior.PUSH, textures, "level1", "level 1", SMALL), 0);
            scene.addMenuBox(new MenuBox(0, 2.5f, 1, 1, MenuBox.Behavior.PUSH, textures, "level2", "level 2", SMALL), 1);
            scene.addMenuBox(new MenuBox(2.5f, 2.5f, 1, 1, MenuBox.Behavior.PUSH, textures, "level3", "level 3", SMALL), 2);
            scene.addMenuBox(new MenuBox(0, -2.5f, 2, 1, MenuBox.Behavior.POP, textures, "", "return", LARGE), 2);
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
            Scene scene = new Scene(window.getWidth(), window.getHeight());
            scene.addMenuBox(new MenuBox(-2, 3f, 1.5f, 0.5f, MenuBox.Behavior.UPDATE, textures, "up", "up: " + Window.getKeyString(controls.get("up")), SMALL), 0);
            scene.addMenuBox(new MenuBox(-2, 1.5f, 1.5f, 0.5f, MenuBox.Behavior.UPDATE, textures, "down", "down: " + Window.getKeyString(controls.get("down")), SMALL), 0);
            scene.addMenuBox(new MenuBox(2, 3f, 1.5f, 0.5f, MenuBox.Behavior.UPDATE, textures, "left", "left: " + Window.getKeyString(controls.get("left")), SMALL), 1);
            scene.addMenuBox(new MenuBox(2, 1.5f, 1.5f, 0.5f, MenuBox.Behavior.UPDATE, textures, "right", "right: " + Window.getKeyString(controls.get("right")), SMALL), 1);
            scene.addMenuBox(new MenuBox(-2, 0f, 1.5f, 0.5f, MenuBox.Behavior.UPDATE, textures, "jump", "jump: " + Window.getKeyString(controls.get("jump")), SMALL), 0);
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
        } else if (sceneName.equals("statsMenu")) {
            Scene scene = new Scene(window.getWidth(), window.getHeight());
            scene.addMenuBox(new MenuBox(-4.25f, 2.5f, 0.75f, 0.5f, MenuBox.Behavior.UPDATE, textures, "sorttime", "time", MEDIUM), 0);
            scene.addMenuBox(new MenuBox(-2.75f, 2.5f, 0.75f, 0.5f, MenuBox.Behavior.UPDATE, textures, "sortanti", "anti time", SMALL), 1);
            scene.addMenuBox(new MenuBox(-1.25f, 2.5f, 0.75f, 0.5f, MenuBox.Behavior.UPDATE, textures, "sortpro", "pro time", SMALL), 2);
            scene.addMenuBox(new MenuBox(0.25f, 2.5f, 0.75f, 0.5f, MenuBox.Behavior.UPDATE, textures, "sortkey", "key", MEDIUM), 3);
            scene.addMenuBox(new MenuBox(1.75f, 2.5f, 0.75f, 0.5f, MenuBox.Behavior.UPDATE, textures, "sortattribute", "attribute", SMALL), 4);
            scene.addMenuBox(new MenuBox(3.25f, 2.5f, 0.75f, 0.5f, MenuBox.Behavior.UPDATE, textures, "sortefficient", "efficient", SMALL), 5);
            scene.addMenuBox(new MenuBox(6, 2.5f, 1, 1f, MenuBox.Behavior.UPDATE, textures, "sortdefault", "default", MEDIUMS), 6);
            scene.addMenuBox(new MenuBox(6, -2.5f, 1, 1, MenuBox.Behavior.POP, textures, "", "return", MEDIUM), 6);
            Map<String, Comparable> map = sm.getSave();
            for (int i = 1; i < GameHandler.NUM_LEVELS + 1; i++) {
                scene.addDisplayBox(new DisplayBox(-6, 3 - (1.5f * i), 1, 0.5f, textures, "level " + i, SMALL));
                scene.addDisplayBox(new DisplayBox(-4.25f, 3 - (1.5f * i), 0.75f, 0.5f, textures, map.get("level" + i + "Time").toString(), SMALL));
                scene.addDisplayBox(new DisplayBox(-2.75f, 3 - (1.5f * i), 0.75f, 0.5f, textures, map.get("level" + i + "AntiTime").toString(), SMALL));
                scene.addDisplayBox(new DisplayBox(-1.25f, 3 - (1.5f * i), 0.75f, 0.5f, textures, map.get("level" + i + "ProTime").toString(), SMALL));
                scene.addDisplayBox(new DisplayBox(0.25f, 3 - (1.5f * i), 0.75f, 0.5f, textures, map.get("level" + i + "Key").toString().toLowerCase(), SMALL));
                scene.addDisplayBox(new DisplayBox(1.75f, 3 - (1.5f * i), 0.75f, 0.5f, textures, map.get("level" + i + "Attributes").toString().toLowerCase(), SMALL));
                scene.addDisplayBox(new DisplayBox(3.25f, 3 - (1.5f * i), 0.75f, 0.5f, textures, map.get("level" + i + "Efficient").toString(), SMALL));
            }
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
    
    private static String readFile(String filename) {
        String data = "";
        try (BufferedReader reader = new BufferedReader(new FileReader("scenes/" + filename + ".scn"))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    data += line;
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        return data;
    } // readFile
    
    private static Scene buildScene(String data, Window window, SaveManager sm, Map<String, Texture> textures, boolean godmode) {
        Map<String, Integer> controlMap = sm.getControls();
        data = data.replaceAll(" ", "");
        data = data.substring(data.indexOf(":") + 1);
        boolean isLevel = Boolean.parseBoolean(data.substring(0, 4));
        data = data.substring(data.indexOf(":") + 1);
        Scene scene;
        int levelNum = -1;
        if (isLevel) {
            float pX = Float.parseFloat(data.substring(0, data.indexOf(",")));
            data = data.substring(data.indexOf(",") + 1);
            float pY = Float.parseFloat(data.substring(0, data.indexOf(",")));
            data = data.substring(data.indexOf(",") + 1);
            float boundL = Float.parseFloat(data.substring(0, data.indexOf(",")));
            data = data.substring(data.indexOf(",") + 1);
            float boundR = Float.parseFloat(data.substring(0, data.indexOf(",")));
            data = data.substring(data.indexOf(",") + 1);
            float boundB = Float.parseFloat(data.substring(0, data.indexOf(",")));
            data = data.substring(data.indexOf(",") + 1);
            float boundT = Float.parseFloat(data.substring(0, data.indexOf(",")));
            data = data.substring(data.indexOf(",") + 1);
            float[] bounds = {boundL, boundR, boundB, boundT};
            levelNum = Integer.parseInt(data.substring(0, data.indexOf(";")));
            scene = new Scene(window.getWidth(), window.getHeight(), pX, pY, bounds, godmode, levelNum);
        } else {
            scene = new Scene(window.getWidth(), window.getHeight());
        }   
        data = data.substring(data.indexOf("[") + 1);
        String currObject;
        for (int i = 0; i < 9; i++) {
            currObject = data.substring(data.indexOf("{") + 1, data.indexOf("}"));
            data = data.substring(data.indexOf("}") + 1);
            boolean birdAdded = false;
            while (!currObject.equals("")) {
                float x = Float.parseFloat(currObject.substring(0, currObject.indexOf(",")));
                currObject = currObject.substring(currObject.indexOf(",") + 1);
                float y = Float.parseFloat(currObject.substring(0, currObject.indexOf(",")));
                currObject = currObject.substring(currObject.indexOf(",") + 1);
                float sizeX = Float.parseFloat(currObject.substring(0, currObject.indexOf(",")));
                currObject = currObject.substring(currObject.indexOf(",") + 1);
                String check = ",";
                if (currObject.indexOf(",") >  currObject.indexOf(";") || !currObject.contains(",")) {
                    check = ";";
                }
                float sizeY = Float.parseFloat(currObject.substring(0, currObject.indexOf(check)));
                currObject = currObject.substring(currObject.indexOf(check) + 1);
                switch (i) {
                    case 0 -> {
                        scene.addObject(new Box(x, y, sizeX, sizeY, textures));
                    }
                    case 1 -> {
                        float bound = Float.parseFloat(currObject.substring(0, currObject.indexOf(",")));
                        currObject = currObject.substring(currObject.indexOf(",") + 1);
                        int start = Integer.parseInt(currObject.substring(0, currObject.indexOf(",")));
                        currObject = currObject.substring(currObject.indexOf(",") + 1);
                        MovingBox.MovementType type = MovingBox.MovementType.valueOf(currObject.substring(0, currObject.indexOf(",")));
                        currObject = currObject.substring(currObject.indexOf(",") + 1);
                        float center = Float.parseFloat(currObject.substring(0, currObject.indexOf(",")));
                        currObject = currObject.substring(currObject.indexOf(",") + 1);
                        float mov = Float.parseFloat(currObject.substring(0, currObject.indexOf(";")));
                        currObject = currObject.substring(currObject.indexOf(";") + 1);
                        scene.addObject(new MovingBox(x, y, sizeX, sizeY, bound, start, type, center, mov, textures));
                    }
                    case 2 -> {
                        scene.addObject(new Spring(x, y, sizeX, sizeY, textures));
                    }
                    case 3 -> {
                        scene.addObject(new Mouse(x, y, sizeX, sizeY, textures));
                    }
                    case 4 -> {
                        scene.addObject(new Bat(x, y, sizeX, sizeY, textures));
                    }
                    case 5 -> {
                        if (birdAdded) {
                            scene.enqueueBird(new Bird(x, y, sizeX, sizeY, textures));
                        } else {
                            scene.addObject(new Bird(x, y, sizeX, sizeY, textures));
                            birdAdded = true;
                        }
                    }
                    case 6 -> {
                        float mov = Float.parseFloat(currObject.substring(0, currObject.indexOf(",")));
                        currObject = currObject.substring(currObject.indexOf(",") + 1);
                        float bound = Float.parseFloat(currObject.substring(0, currObject.indexOf(",")));
                        currObject = currObject.substring(currObject.indexOf(",") + 1);
                        int start = Integer.parseInt(currObject.substring(0, currObject.indexOf(";")));
                        currObject = currObject.substring(currObject.indexOf(";") + 1);
                        scene.addObject(new Crab(x, y, sizeX, sizeY, mov, bound, start,textures));
                    }
                    case 7 -> {
                        float mov = Float.parseFloat(currObject.substring(0, currObject.indexOf(",")));
                        currObject = currObject.substring(currObject.indexOf(",") + 1);
                        float bound = Float.parseFloat(currObject.substring(0, currObject.indexOf(",")));
                        currObject = currObject.substring(currObject.indexOf(",") + 1);
                        int start = Integer.parseInt(currObject.substring(0, currObject.indexOf(";")));
                        currObject = currObject.substring(currObject.indexOf(";") + 1);
                        scene.addObject(new Whale(x, y, sizeX, sizeY, mov, bound, start,textures));
                    }
                    case 8 -> {
                        String next;
                        if (levelNum + 1 > GameHandler.NUM_LEVELS) {
                            next = null;
                        } else {
                            next = "level" + (levelNum + 1);
                            System.out.println(next);
                        }
                        scene.addObject(new Goal(x, y, sizeX, sizeY, textures, "level" + levelNum, next));
                    }
                }
            }
        }
        String menuBoxes = data.substring(data.indexOf("{") + 1, data.indexOf("}"));
        while (!menuBoxes.equals("")) {
            float x = Float.parseFloat(menuBoxes.substring(0, menuBoxes.indexOf(",")));
            menuBoxes = menuBoxes.substring(menuBoxes.indexOf(",") + 1);
            float y = Float.parseFloat(menuBoxes.substring(0, menuBoxes.indexOf(",")));
            menuBoxes = menuBoxes.substring(menuBoxes.indexOf(",") + 1);
            float sizeX = Float.parseFloat(menuBoxes.substring(0, menuBoxes.indexOf(",")));
            menuBoxes = menuBoxes.substring(menuBoxes.indexOf(",") + 1);
            float sizeY = Float.parseFloat(menuBoxes.substring(0, menuBoxes.indexOf(",")));
            menuBoxes = menuBoxes.substring(menuBoxes.indexOf(",") + 1);
            MenuBox.Behavior behavior = MenuBox.Behavior.valueOf(menuBoxes.substring(0, menuBoxes.indexOf(",")));
            menuBoxes = menuBoxes.substring(menuBoxes.indexOf(",") + 1);
            String pointTo = menuBoxes.substring(0, menuBoxes.indexOf(","));
            menuBoxes = menuBoxes.substring(menuBoxes.indexOf(",") + 1);
            String name = menuBoxes.substring(0, menuBoxes.indexOf(","));
            menuBoxes = menuBoxes.substring(menuBoxes.indexOf(",") + 1);
            String sizeName = menuBoxes.substring(0, menuBoxes.indexOf(","));
            menuBoxes = menuBoxes.substring(menuBoxes.indexOf(",") + 1);
            float size = 0f;
            switch (sizeName) {
                case "SMALL" -> {
                    size = SMALL;
                }
                case "MEDIUM" -> {
                    size = MEDIUM;
                }
                case "MEDIUMS" -> {
                    size = MEDIUMS;
                }
                case "LARGE" -> {
                    size = LARGE;
                }
            }
            int menuBoxPlace = Integer.parseInt(menuBoxes.substring(0, menuBoxes.indexOf(";")));
            menuBoxes = menuBoxes.substring(menuBoxes.indexOf(";") + 1);
            scene.addMenuBox(new MenuBox(x, y, sizeX, sizeY, behavior, textures, pointTo, name, size), menuBoxPlace);
        }
        float[] positions = new float[]{
            -5f, 20f, 0f,
            -5f, -2f, 0f,
            60f, -2f, 0f,
            60f, 20f, 0f,};
        float[] texture = new float[]{
            0f, 1f, 0f,
            0f, 0f, 0f,
            1f, 0f, 0f,
            1f, 1f, 0f,};
        int[] indices = new int[]{
            0, 1, 3, 3, 1, 2,};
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
        Mesh mesh = new Mesh(positions, texture, indices);
        scene.addSprite("background", new Sprite(textures.get("background"), defMesh));
        scene.getSprites().get("background").updateMesh(mesh);
        scene.addSprite("cursor", new Sprite(textures.get("cursor"), defMesh));
        scene.addSprite("player", new Sprite(textures.get("kila"), defMesh));
        return scene;
    } // buildScene
    
    private static void addLevelDisplay(Scene scene, Map<String, Texture> textures) {
        scene.addDisplayBox(new DisplayBox(10, 0, 1, 0.5f, textures, "time: ", SMALL));
        scene.addDisplayBox(new DisplayBox(10, 0, 1, 0.5f, textures, "health: ", SMALL));
        scene.addDisplayBox(new DisplayBox(10, 0, 1, 0.5f, textures, "x: ", SMALL));
        scene.addDisplayBox(new DisplayBox(10, 0, 1, 0.5f, textures, "y: ", SMALL));
        scene.addDisplayBox(new DisplayBox(10, 0, 1, 0.5f, textures, "hspd: ", SMALL));
        scene.addDisplayBox(new DisplayBox(10, 0, 1, 0.5f, textures, "vspd: ", SMALL));
        scene.addDisplayBox(new DisplayBox(10, 0, 1, 0.5f, textures, "gear: ", SMALL));
        scene.addDisplayBox(new DisplayBox(10, 0, 1, 0.5f, textures, "", SMALL));
        scene.addDisplayBox(new DisplayBox(10, 0, 1, 0.5f, textures, "enemies: ", SMALL));
    }

} // SceneBuilder
