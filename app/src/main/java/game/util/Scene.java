package game.util;

import game.interfaces.*;
import game.element.*;

import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;
import java.util.Queue;
import java.util.LinkedList;

public class Scene {

    private Map<String, Sprite> sprites;
    private Ortho ortho;
    private Camera camera;
    private List<GameObject> objects;
    private List<List<MenuBox>> menuBoxes;
    private List<DisplayBox> displayBoxes;
    private Player player;
    private Cursor cursor;
    private float[] bounds;
    private boolean isLevel;
    private boolean touchedGoal;
    private Queue<Bird> birds;
    private int numEnemies;
    private int totalEnemies;
    private int levelNum;

    public Scene(int width, int height, float x, float y, float[] bounds, boolean godmode, int levelNum) {
        sprites = new HashMap<>();
        ortho = new Ortho(width, height);
        camera = new Camera(x, y);
        objects = new ArrayList<>();
        menuBoxes = new ArrayList<>();
        displayBoxes = new ArrayList<>();
        player = new Player(x, y, godmode);
        cursor = new Cursor();
        this.bounds = bounds;
        this.isLevel = true;
        touchedGoal = false;
        birds = new LinkedList<>();
        numEnemies = 0;
        this.levelNum = levelNum;
    } // Scene

    public Scene(int width, int height) {
        sprites = new HashMap<>();
        ortho = new Ortho(width, height);
        camera = new Camera(0, 0);
        objects = new ArrayList<>();
        menuBoxes = new ArrayList<>();
        displayBoxes = new ArrayList<>();
        player = new Player(0, 0, false);
        cursor = new Cursor();
        this.bounds = new float[]{-10, 10, -10, 10};
        this.isLevel = false;
        touchedGoal = false;
        birds = new LinkedList<>();
        numEnemies = 0;
        this.levelNum = -1;
    } // Scene
    
    public Player getPlayer() {
        return player;
    } // getPlayer

    public Cursor getCursor() {
        return cursor;
    } // getCursor

    public float[] getBounds() {
        return bounds;
    } // getBounds

    public void addSprite(String spriteId, Sprite sprite) {
        sprites.put(spriteId, sprite);
    } // addMesh

    public Map<String, Sprite> getSprites() {
        return sprites;
    } // getMeshes

    public Ortho getOrtho() {
        return ortho;
    } // getOrtho
    
    public int getLevelNum() {
         return levelNum;
    } // getLevelNum

    public void resize(int width, int height) {
        ortho.updateOrtho(width, height);
    } //resize
    
    public void enqueueBird(Bird b) {
        birds.add(b);
        numEnemies++;
        totalEnemies++;
    } // enqueueBird

    public void dequeueBird() {
        if (!birds.isEmpty()) {
            objects.add(birds.remove());
        }
    } // deuqueueBird

    public void cleanup() {
        sprites.values().forEach(Sprite::cleanup);
        for (GameObject o : objects) {
            o.cleanup();
        }
        for (List<MenuBox> lmb : menuBoxes) {
            for (MenuBox mb : lmb) {
                mb.cleanup();
            }
        }
        for (DisplayBox db : displayBoxes) {
            db.cleanup();
        }
    } // cleanup

    public Camera getCamera() {
        return camera;
    } // Camera 

    public List<GameObject> getObjects() {
        return objects;
    } // getObjects

    public void addObject(GameObject object) {
        objects.add(object);
        if (object.isEnemy()) {
            numEnemies++;
            totalEnemies++;
        }
    } // addObject

    public int getNumEnemies() {
        return numEnemies;
    } // getNumEnemies
    
    public void decreaseNumEnemies() {
        numEnemies--;
    } // decreaseNumEnemies
    
    public int getTotalEnemies() {
        return totalEnemies;
    } // getTotalEnemies
    
    public boolean isLevel() {
        return isLevel;
    } // isLevel
    
    public boolean getTouchedGoal() {
        return touchedGoal;
    } // getTouchedGoal
    
    public void setTouchedGoal(boolean b) {
        touchedGoal = b;
    } // setTouchedGoal

    public void addMenuBox(MenuBox box, int x) {
        if (x < menuBoxes.size()) {
            menuBoxes.get(x).add(box);
        } else if (x == menuBoxes.size()) {
            menuBoxes.add(new ArrayList<>());
            menuBoxes.get(x).add(box);
        }
    } // addMenuBox
    
    public void replaceMenuBoxes(List<List<MenuBox>> newMenuBoxes) {
        menuBoxes = newMenuBoxes;
    } // removeMenuBoxes
    
    public List<List<MenuBox>> getMenuBoxes() {
        return menuBoxes;
    } // getMenuBoxes

    public void addDisplayBox(DisplayBox box) {
        displayBoxes.add(box);
    } // addDisplayBox

    public List<DisplayBox> getDisplayBoxes() {
        return displayBoxes;
    } // getDisplayBoxes
    
} // Scene
