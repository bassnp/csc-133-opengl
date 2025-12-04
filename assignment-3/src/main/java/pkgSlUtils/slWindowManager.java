// Jaden Bruha, Assignment 3, CSC 133-09, Fall 2024

package pkgSlUtils;

import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.*;
import java.nio.IntBuffer;

import static org.lwjgl.glfw.GLFW.*;
import static org.lwjgl.system.MemoryUtil.*;

public class slWindowManager {
    private static slWindowManager self = new slWindowManager();
    private long winId = NULL;

    public slWindowManager() {}

    public static slWindowManager get() {
        return self;
    }

    public void initGLFWWindow(int win_width, int win_height, String win_name) {
        // Ensure init
        if (!glfwInit())
            throw new IllegalStateException("Unable to initialize GLFW");

        glfwWindowHint(GLFW_RESIZABLE, GLFW_FALSE);

        // Pop up window
        winId = glfwCreateWindow(win_width, win_height, win_name, NULL, NULL);
        if (winId == NULL)
            throw new RuntimeException("Failed to create the GLFW window");

        // Make current
        glfwMakeContextCurrent(winId);
        GL.createCapabilities();
    }

    public boolean isClosed() {
        return glfwWindowShouldClose(winId);
    }

    public void swapBuffers() {
        glfwSwapBuffers(winId);
    }

    public void closeWindow() {
        glfwDestroyWindow(winId);
    }

    public int[] getSize() {
        IntBuffer w = BufferUtils.createIntBuffer(1);
        IntBuffer h = BufferUtils.createIntBuffer(1);
        glfwGetWindowSize(winId, w, h);

        return new int[]{w.get(0), h.get(0)};
    }
}