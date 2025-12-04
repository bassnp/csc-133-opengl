// Jaden Bruha, Assignment 3, CSC 133-09, Fall 2024

package pkgSlRenderer;

import static org.lwjgl.glfw.GLFW.glfwPollEvents;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import pkgSlUtils.slWindowManager;

import java.nio.FloatBuffer;
import java.util.Random;

public class slRenderEngine {
    private final int CIRCLE_SEGMENTS = 40;
    private final int CIRCLE_COUNT = 100;
    private final float CIRCLE_RADIUS = 0.05f;
    private final int FRAME_INTERVAL = 50;

    Random rand;
    public slRenderEngine() {
        rand = new Random();
    }

    slWindowManager windowManager = null;
    public void initOpenGL(slWindowManager _windowManager) {
        windowManager = _windowManager;
    }

    public void render() {
        // Main loop
        while (!windowManager.isClosed()) {
            glfwPollEvents();

            // Clear the screen
            GL11.glClear(GL11.GL_COLOR_BUFFER_BIT | GL11.GL_DEPTH_BUFFER_BIT);

            // Set background
            GL11.glClearColor(0f, 0f, 1f, 1f);

            // Draw the circles
            for(int i = 0; i < CIRCLE_COUNT; ++i) {
                GL11.glBegin(GL11.GL_TRIANGLE_FAN);

                // Keep inside window
                float bounds = 1f - CIRCLE_RADIUS;
                float _x = (rand.nextFloat() * 2 - 1) * bounds;
                float _y = (rand.nextFloat() * 2 - 1) * bounds;

                FloatBuffer vertices = createCircle(_x, _y, CIRCLE_RADIUS, CIRCLE_SEGMENTS);

                // Draw Triangles from Fan
                GL11.glColor4f(rand.nextFloat(), rand.nextFloat(), rand.nextFloat(), 1f);
                for (int j = 0; j < vertices.limit() / 2; j++) {
                    float x = vertices.get(j * 2);
                    float y = vertices.get(j * 2 + 1);
                    GL11.glVertex2f(x, y);
                }

                GL11.glEnd();
            }
            windowManager.swapBuffers();

            // Delay
            try {
                Thread.sleep(FRAME_INTERVAL);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        windowManager.closeWindow();
    }

    private FloatBuffer createCircle(float x, float y, float r, int segments) {
        FloatBuffer vertices = BufferUtils.createFloatBuffer((segments + 2) * 2);

        vertices.put(x).put(y); // Init
        for (int i = -1; i < segments; i++) { // Init at -1 start early
            float angle = (float) (i * 2 * Math.PI / segments);
            float new_x = x + r * (float) Math.cos(angle);
            float new_y = y + r * (float) Math.sin(angle);
            vertices.put(new_x).put(new_y); // v, v1
        }

        vertices.flip();
        return vertices;
    }
}

