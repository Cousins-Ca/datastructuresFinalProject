package game.util;

import java.util.Stack;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import java.text.DecimalFormat;

import game.element.*;
import game.interfaces.*;

public class GameHandler {

    public enum GameState {
        MENU,
        LEVEL;
    }

    public static final int NUM_LEVELS = 3;
    
    private final Window window;
    private RenderHandler render;
    private Stack<String> scenes;
    private Scene currentScene;
    private InputHandler input;
    private GameState gameState;
    private SaveManager saveManager;
    private boolean popStack;
    private final Map<String, Texture> textures;
    private float time;
    private int counter = 0;
    private boolean godmodeActive = false;

    public GameHandler(String title) {
        window = new Window(title);
        render = new RenderHandler();
        scenes = new Stack<>();
        saveManager = new SaveManager();
        currentScene = null;
        input = new InputHandler(saveManager);
        gameState = GameState.MENU;
        popStack = false;
        textures = new HashMap<>();
        time = 0;
    } // GameHandler

    private void loadTextures() {
        textures.put("background", new Texture("Background-PLACEHOLDER.png"));
        textures.put("bat", new Texture("Bat-PLACEHOLDER.png"));
        textures.put("bird", new Texture("Bird-PLACEHOLDER.png"));
        textures.put("box", new Texture("Box-PLACEHOLDER.png"));
        textures.put("crab", new Texture("Crab-PLACEHOLDER.png"));
        textures.put("cursor", new Texture("Cursor-PLACEHOLDER.png"));
        textures.put("font", new Texture("Font-PLACEHOLDER.png"));
        textures.put("kila", new Texture("Kila-PLACEHOLDER.png"));
        textures.put("menuBox", new Texture("MenuBox-PLACEHOLDER.png"));
        textures.put("mouse", new Texture("Mouse-PLACEHOLDER.png"));
        textures.put("spring", new Texture("Spring-PLACEHOLDER.png"));
        textures.put("whale", new Texture("Whale-PLACEHOLDER.png"));
        textures.put("goal", new Texture("Goal-PLACEHOLDER.png"));
        time = 0;
    } // loadTextures
    
    public void init() {
        loadTextures();
        scenes.push("topMenu");
        currentScene = SceneBuilder.buildScene(scenes.peek(), window, false, saveManager, textures);
    } // init

    public GameState getState() {
        return gameState;
    } // getState

    public void cleanup() {
        render.cleanup();
        window.cleanup();
        for (Texture t : textures.values()) {
            t.cleanup();
        }
    } // cleanup

    public void run() {
        int prevHeight = window.getHeight();
        int prevWidth = window.getWidth();
        while (!scenes.isEmpty() && !window.windowShouldClose()) {
            window.pollEvents();
            // resizes ortho matrix if the height or width of window has changed
            if (window.getHeight() != prevHeight || window.getWidth() != prevWidth) {
                prevHeight = window.getHeight();
                prevWidth = window.getWidth();
                currentScene.resize(window.getHeight(), window.getWidth());
            }
            time += 1 / 60f;
            if (gameState.equals(GameState.LEVEL)) {
                input.inputLevel(window, currentScene.getPlayer());
                updateLevel();
            } else if (gameState.equals(GameState.MENU)) {
                input.inputMenu(window, currentScene.getCursor(), saveManager);
                updateMenu();
            }
            render.render(window, currentScene, this);
            if (input.getOpenMenu()) {
                gameState = GameState.MENU;
                float f = 2.5f;
                currentScene.getCursor().setX(0);
                currentScene.getCursor().setY(0);
                for (MenuBox mb : currentScene.getMenuBoxes().get(0)) {
                    mb.update(currentScene.getCamera().getPosition().x, currentScene.getCamera().getPosition().y + f, textures);
                    f -= 2.5;
                }
            } else if (currentScene.getTouchedGoal()) {
                currentScene.setTouchedGoal(false);
                gameState = GameState.MENU;
                float f = -5;
                currentScene.getCursor().setX(0);
                currentScene.getCursor().setY(0);
                
                saveManager.updateSave(time, currentScene.getNumEnemies(), currentScene.getTotalEnemies(), currentScene.getPlayer().getHealth(), currentScene.getLevelNum(), godmodeActive);
                for (List<MenuBox> lmb : currentScene.getMenuBoxes()) {
                    lmb.get(0).update(currentScene.getCamera().getPosition().x + f, currentScene.getCamera().getPosition().y, textures);
                    f += 5;
                }
            }
            if (popStack) {
                currentScene.cleanup();
                loadTextures();
                scenes.pop();                
                if (!scenes.isEmpty()) {
                    currentScene = SceneBuilder.buildScene(scenes.peek(), window, godmodeActive, saveManager, textures);
                    currentScene.getCursor().setX(0);
                    currentScene.getCursor().setY(0);
                }
                popStack = false;
            }
            window.update();
        }
        cleanup();
    } // loop

    private void updateLevel() {
        float x = input.getPlayerX();
        float y = input.getPlayerY();
        float forceX = 0f;
        float forceY = 0f;
        boolean hitWall = false;
        boolean hitCeil = false;
        boolean hitFloor = false;
        boolean grounded = false;
        boolean moved = false;
        List<GameObject> objects = currentScene.getObjects();
        for (int i = 0; i < objects.size(); i++) {
            objects.get(i).update();
            if (currentScene.getPlayer().checkCollision(objects.get(i), x, y)) {
                objects.get(i).handleCollision(currentScene, x, y, moved);
                x = objects.get(i).getPlayerX();
                y = objects.get(i).getPlayerY();
            }
            if (Math.abs(y - objects.get(i).getY() - objects.get(i).getSizeY()) < 0.11
                    && (x - currentScene.getPlayer().getSizeX()) < (objects.get(i).getX() + objects.get(i).getSizeX())
                    && (x + currentScene.getPlayer().getSizeX()) > (objects.get(i).getX() - objects.get(i).getSizeX())
                    && currentScene.getPlayer().getVSpd() <= 0) {
                objects.get(i).handleTouch(currentScene, x, y);
                if (!moved || Math.abs(x) + objects.get(i).getForceX() < Math.abs(x)) {
                    forceX = objects.get(i).getForceX();
                }
                if (!moved || Math.abs(y) + objects.get(i).getForceY() < Math.abs(y)) {
                    forceY = objects.get(i).getForceY();
                }
                x = objects.get(i).getPlayerX() + forceX;
                y = objects.get(i).getPlayerY();
            }
            if (!hitWall) {
                hitWall = objects.get(i).getHitWall();
            }
            if (!hitCeil) {
                hitCeil = objects.get(i).getHitCeil();
            }
            if (!hitFloor) {
                hitFloor = objects.get(i).getHitFloor();
            }
            if (!grounded) {
                grounded = objects.get(i).getGrounded();
            }
            if (!moved) {
                moved = objects.get(i).getMoved();
            }
        }
        if (!grounded && currentScene.getPlayer().getState().equals(Player.State.GROUNDED)) {
            currentScene.getPlayer().setState(Player.State.AIRBORNE);
            currentScene.getPlayer().activateMidAirJump();
        }
        if (hitWall) {
            counter += 1;
        } else {
            counter = 0;
        }
        if (counter >= 10) {
            currentScene.getPlayer().updateFlow(-1);
        }
        currentScene.getPlayer().updatePosition(x, y, hitWall, hitCeil, hitFloor);
        if ((currentScene.getPlayer().getState().equals(Player.State.GROUNDED)
                || currentScene.getPlayer().getState().equals(Player.State.BOUNCE))
                && forceY >= 0) {
            currentScene.getPlayer().setVSpd(currentScene.getPlayer().getVSpd() + forceY);
        }
        Camera camera = currentScene.getCamera();
        List<DisplayBox> dispList = currentScene.getDisplayBoxes();
        DecimalFormat df = new DecimalFormat("#.###");
        camera.updatePosition(currentScene.getPlayer().getX() + (currentScene.getPlayer().getHSpd() + forceX) * 50, currentScene.getPlayer().getY() + (currentScene.getPlayer().getVSpd() + forceY) * 8);
        dispList.get(0).update(camera.getPosition().x + 7, camera.getPosition().y + 4, "time: " + df.format(time), textures);
        dispList.get(1).update(camera.getPosition().x + 7, camera.getPosition().y + 3, "health: " + currentScene.getPlayer().getHealth(), textures);
        dispList.get(2).update(camera.getPosition().x + 7, camera.getPosition().y + 2, "x: " + df.format(currentScene.getPlayer().getX()), textures);
        dispList.get(3).update(camera.getPosition().x + 7, camera.getPosition().y + 1, "y: " + df.format(currentScene.getPlayer().getY()), textures);
        dispList.get(4).update(camera.getPosition().x + 7, camera.getPosition().y, "hspd: " + df.format(currentScene.getPlayer().getHSpd() + forceX), textures);
        dispList.get(5).update(camera.getPosition().x + 7, camera.getPosition().y - 1, "vspd: " + df.format(currentScene.getPlayer().getVSpd() + forceY), textures);
        dispList.get(6).update(camera.getPosition().x + 7, camera.getPosition().y - 2, "gear: " + currentScene.getPlayer().getFlow().toString().toLowerCase(), textures);
        dispList.get(7).update(camera.getPosition().x + 7, camera.getPosition().y - 3, currentScene.getPlayer().getState().toString().toLowerCase(), textures);
        dispList.get(8).update(camera.getPosition().x + 7, camera.getPosition().y - 4, "enemies: " + currentScene.getNumEnemies(), textures);
        // mesh parameters for currentScene.getPlayer()
        float[] positions = new float[]{
            currentScene.getPlayer().getX() + 0.25f, currentScene.getPlayer().getY() + 1.0f, 0f,
            currentScene.getPlayer().getX() + 0.25f, currentScene.getPlayer().getY(), 0f,
            currentScene.getPlayer().getX() - 0.25f, currentScene.getPlayer().getY(), 0f,
            currentScene.getPlayer().getX() - 0.25f, currentScene.getPlayer().getY() + 1.0f, 0f,};
        float[] texture = new float[]{
            1f, 0f, 0f,
            1f, 1f, 0f,
            0f, 1f, 0f,
            0f, 0f, 0f};
        int[] indices = new int[]{
            0, 1, 3, 3, 1, 2,};
        Mesh mesh = new Mesh(positions, texture, indices);
        // cleans up previous currentScene.getPlayer() sprite to prevent memory leak
        if (currentScene.getSprites().get("player").getMesh() != null) {
            currentScene.getSprites().get("player").getMesh().cleanup();
        }
        currentScene.getSprites().get("player").updateMesh(mesh);
        if (currentScene.getPlayer().getHealth() == 0 || currentScene.getPlayer().outOfBounds(currentScene.getBounds())) {
            currentScene.cleanup();
            loadTextures();
            currentScene = SceneBuilder.buildScene(scenes.peek(), window, godmodeActive, saveManager, textures);
        }
    } // updateLevel

    private void updateMenu() {
        int x = input.getCursorX();
                int y = input.getCursorY();
                int xSize = currentScene.getMenuBoxes().size();
                int[] ySizes = new int[xSize];
                for (int i = 0; i < xSize; i++) {
                    ySizes[i] = currentScene.getMenuBoxes().get(i).size();
                }
                if (x < 0) {
                    x = 0;
                }
                if (y < 0) {
                    y = 0;
                }
                if (x < xSize) {
                    currentScene.getCursor().setX(x);
                } else {
                    x = xSize - 1;
                }
                if (x < xSize && y < ySizes[x]) {
                    currentScene.getCursor().setY(y);
                } else {
                    y = ySizes[x] - 1;
                }
        if (input.getCancel()) {
            x = xSize - 1;
            y = ySizes[x] - 1;
            currentScene.getCursor().setX(x);
            currentScene.getCursor().setY(y);
            input.setHeldCursorPos(x, y);
        }
        MenuBox currBox = currentScene.getMenuBoxes().get(x).get(y);
        float[] positions = new float[]{
            currBox.getX() + currBox.getSizeX() + 0.15f, currBox.getY() - currBox.getSizeY() + 0.1f, 0,
            currBox.getX() + currBox.getSizeX() + 0.15f, currBox.getY() - currBox.getSizeY() - 0.15f, 0,
            currBox.getX() + currBox.getSizeX() - 0.1f, currBox.getY() - currBox.getSizeY() - 0.15f, 0,
            currBox.getX() + currBox.getSizeX() - 0.1f, currBox.getY() - currBox.getSizeY() + 0.1f, 0,};
        float[] texture = new float[]{
            1f, 0f, 0f,
            1f, 1f, 0f,
            0f, 1f, 0f,
            0f, 0f, 0f};
        int[] indices = new int[]{
            0, 1, 3, 3, 1, 2};
        Mesh mesh = new Mesh(positions, texture, indices);
        // cleans up previous cursor mesh to prevent memory leak
        if (currentScene.getSprites().get("cursor").getMesh() != null) {
            currentScene.getSprites().get("cursor").getMesh().cleanup();
        }
        currentScene.getSprites().get("cursor").updateMesh(mesh);
        int newControl = input.getNewControl();
        if (newControl != -1) {
            input.updateControl(currBox.getString(), newControl, saveManager, currBox, textures);
        }
        if (input.getSelect()) {
            switch (currBox.getBehavior()) {
                case POP -> {
                    popStack = true;
                }
                case PUSH, LOAD -> {
                    if (currBox.getBehavior().equals(MenuBox.Behavior.LOAD)) {
                        scenes.pop();
                    }
                    currentScene.cleanup();
                    loadTextures();
                    scenes.push(currBox.getString());
                    currentScene = SceneBuilder.buildScene(scenes.peek(), window, godmodeActive, saveManager, textures);
                    gameState = (currentScene.isLevel() ? GameState.LEVEL : GameState.MENU);
                }
                case CLOSE ->
                    gameState = GameState.LEVEL;
                case UPDATE -> {
                    String currString = currBox.getString();
                    if (currString.equals("reset")) {
                        saveManager.resetControls();
                        input.resetControls(saveManager);
                        currentScene.cleanup();
                        loadTextures();
                        currentScene = SceneBuilder.buildScene(scenes.peek(), window, godmodeActive, saveManager, textures);
                    } else if (currString.equals("godmode")) {
                        godmodeActive = !godmodeActive;
                    } else if (currString.substring(0, 4).equals("sort")) {
                        sortStats(currString.substring(4));
                    } else {
                        input.setPolling(true);
                    }
                }
            }
        }
    } // updateMenu

    private void sortStats(String s) {
        Map<String, Comparable> map = saveManager.getSave();
        String toGet = "level";
        switch (s) {
            case "time" -> {
                toGet += "Time";
            }
            case "anti" -> {
                toGet += "AntiTime";
            }
            case "pro" -> {
                toGet += "ProTime";
            }
            case "key" -> {
                toGet += "Key";
            }
            case "attribute" -> {
                toGet += "Attributes";
            }
            case "efficient" -> {
                toGet += "Efficient";
            }
            default -> {
                toGet = null;
            }
        }
        List<Comparable> list = new ArrayList<>();
        List<Integer> levelNumList = new ArrayList<>();
        for (int i = 1; i < NUM_LEVELS + 1; i++) {
            if (toGet != null) {
                list.add(map.get(toGet.substring(0, 5) + i + toGet.substring(5)));
            } else {
                list.add(i);
            }
            levelNumList.add(i);
        }
        mergeSort(list, levelNumList);
        List<DisplayBox> dispList = currentScene.getDisplayBoxes();
        DecimalFormat df = new DecimalFormat("#.##");
        System.out.println(list + ", " + levelNumList);
        for (int i = 0; i < NUM_LEVELS * 7; i += 7) {
            dispList.get((levelNumList.get(i / 7) - 1) * 7).update(-6, 3 - (1.5f * (i / 7 + 1)), textures);
            dispList.get(((levelNumList.get(i / 7) - 1) * 7) + 1).update(-4.25f, 3 - (1.5f * (i / 7 + 1)), textures);
            dispList.get(((levelNumList.get(i / 7) - 1) * 7) + 2).update(-2.75f, 3 - (1.5f * (i / 7 + 1)), textures);
            dispList.get(((levelNumList.get(i / 7) - 1) * 7) + 3).update(-1.25f, 3 - (1.5f * (i / 7 + 1)), textures);
            dispList.get(((levelNumList.get(i / 7) - 1) * 7) + 4).update(0.25f, 3 - (1.5f * (i / 7 + 1)), textures);
            dispList.get(((levelNumList.get(i / 7) - 1) * 7) + 5).update(1.75f, 3 - (1.5f * (i / 7 + 1)), textures);
            dispList.get(((levelNumList.get(i / 7) - 1) * 7) + 6).update(3.25f, 3 - (1.5f * (i / 7 + 1)), textures);
        }
    } // sortStats
    
    private void mergeSort(List<Comparable> list, List<Integer> levelNumList) {
        if (list.size() != 1) {
            int half = (int) Math.ceil(list.size() / 2);
            List<Comparable> left = new ArrayList<>();
            List<Integer> leftNum = new ArrayList<>();
            List<Comparable> right = new ArrayList<>();
            List<Integer> rightNum = new ArrayList<>();
            for (int i = 0; i < half; i++) {
                left.add(list.get(i));
                leftNum.add(levelNumList.get(i));
            }
            for (int i = 0; i < list.size() - half; i++) {
                right.add(list.get(i + half));
                rightNum.add(levelNumList.get(i + half));
            }
            mergeSort(left, leftNum);
            mergeSort(right, rightNum);

            int leftIndex = 0;
            int rightIndex = 0;
            int index = 0;
            while (leftIndex < left.size() && rightIndex < right.size()) {
                if (left.get(leftIndex).compareTo(right.get(rightIndex)) <= 0) {
                    list.set(index, left.get(leftIndex));   
                    levelNumList.set(index, leftNum.get(leftIndex));   
                    leftIndex++;
                    index++;
                } else {
                    list.set(index, right.get(rightIndex));
                    levelNumList.set(index, rightNum.get(rightIndex));  
                    rightIndex++;
                    index++;
                }                
            }
            while (leftIndex < left.size()) {
                list.set(index, left.get(leftIndex));
                levelNumList.set(index, leftNum.get(leftIndex));
                leftIndex++;
                index++;
            }
            while (rightIndex < right.size()) {
                list.set(index, right.get(rightIndex));
                levelNumList.set(index, rightNum.get(rightIndex));  
                rightIndex++;
                index++;
            }
        }
    } // mergeSort
    
} // GameHandler
