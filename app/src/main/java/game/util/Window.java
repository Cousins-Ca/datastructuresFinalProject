package game.util;

import org.lwjgl.glfw.GLFW;
import org.lwjgl.glfw.GLFWKeyCallback;
import org.lwjgl.glfw.GLFWFramebufferSizeCallback;
import org.lwjgl.opengl.GL46;
import org.lwjgl.opengl.GL;

import static org.lwjgl.glfw.Callbacks.glfwFreeCallbacks;

import static org.lwjgl.system.MemoryUtil.NULL;

public class Window {

    private GLFWFramebufferSizeCallback sizeCallback = new GLFWFramebufferSizeCallback() {
        // callback updates viewport every time the window is resized   
        @Override
        public void invoke(long window, int width, int height) {
            GL46.glViewport(0, 0, width, height);
        }
    };

    private GLFWKeyCallback keyCallback = new GLFWKeyCallback() {
        // callback gives key pressed for InputHandler's polling
        @Override
        public void invoke(long window, int key, int scancode, int action, int mods) {
            lastKeyPressed = key;
        }
    };

    private long window;
    private int height;
    private int width;
    private int lastKeyPressed;

    public Window(String title) {
        lastKeyPressed = 0;
        if (!GLFW.glfwInit()) {
            throw new IllegalStateException("Unable to initialize GLFW");
        }
        // sets up window and window hints
        GLFW.glfwDefaultWindowHints();
        GLFW.glfwWindowHint(GLFW.GLFW_VISIBLE, GL46.GL_FALSE);
        GLFW.glfwWindowHint(GLFW.GLFW_CONTEXT_VERSION_MAJOR, 3);
        GLFW.glfwWindowHint(GLFW.GLFW_CONTEXT_VERSION_MINOR, 2);
        GLFW.glfwWindowHint(GLFW.GLFW_MAXIMIZED, GL46.GL_TRUE);
        GLFW.glfwWindowHint(GLFW.GLFW_OPENGL_PROFILE, GLFW.GLFW_OPENGL_CORE_PROFILE);
        GLFW.glfwWindowHint(GLFW.GLFW_OPENGL_FORWARD_COMPAT, GL46.GL_TRUE);
        width = 800;
        height = 600;

        window = GLFW.glfwCreateWindow(width, height, title, NULL, NULL);
        if (window == NULL) {
            throw new RuntimeException("Failed to create the GLFW window");
        }
        GLFW.glfwMakeContextCurrent(window);
        GLFW.glfwSetKeyCallback(window, keyCallback);
        GLFW.glfwSetFramebufferSizeCallback(window, sizeCallback);

        // vsync active
        GLFW.glfwSwapInterval(1);
        GLFW.glfwShowWindow(window);

    } // Window

    public int getHeight() {
        return height;
    } // getHeight

    public int getWidth() {
        return width;
    } // getWidth

    public long getWindow() {
        return window;
    } // getWindow 

    public boolean keyIsPressed(int keyCode) {
        return GLFW.glfwGetKey(window, keyCode) == GLFW.GLFW_PRESS;
    } // isKeyPressed

    public int getLastKeyPressed() {
        return lastKeyPressed;
    } // getLastKeyPressed

    public void setLastKeyPressed(int i) {
        lastKeyPressed = i;
    }

    public void pollEvents() {
        GLFW.glfwPollEvents();
    } // pollEvents

    public void update() {
        GLFW.glfwSwapBuffers(window);
    } // update

    public boolean windowShouldClose() {
        return GLFW.glfwWindowShouldClose(window);
    } // windowShouldClose

    public static String getKeyString(int key) {
        String add = GLFW.glfwGetKeyName((key), GLFW.glfwGetKeyScancode(key));
        if (add == null) {
            switch (key) {
                case (GLFW.GLFW_KEY_ESCAPE) ->
                    add = "esc";
                case (GLFW.GLFW_KEY_LEFT) ->
                    add = "left";
                case (GLFW.GLFW_KEY_RIGHT) ->
                    add = "right";
                case (GLFW.GLFW_KEY_UP) ->
                    add = "up";
                case (GLFW.GLFW_KEY_DOWN) ->
                    add = "down";
                case (GLFW.GLFW_KEY_SPACE) ->
                    add = "space";
                case (GLFW.GLFW_KEY_LEFT_ALT) ->
                    add = "left alt";
                case (GLFW.GLFW_KEY_RIGHT_ALT) ->
                    add = "right alt";
                case (GLFW.GLFW_KEY_LEFT_CONTROL) ->
                    add = "left control";
                case (GLFW.GLFW_KEY_RIGHT_CONTROL) ->
                    add = "right control";
                case (GLFW.GLFW_KEY_LEFT_SHIFT) ->
                    add = "left shift";
                case (GLFW.GLFW_KEY_RIGHT_SHIFT) ->
                    add = "right shift";
                default ->
                    add = "?";
            }
        }
        return add;
    } // getKeyString

    public void cleanup() {
        glfwFreeCallbacks(window);
        GLFW.glfwDestroyWindow(window);
        GLFW.glfwTerminate();
    } // cleanup

} // Window
