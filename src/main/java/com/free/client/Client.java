package com.free.client;

import com.free.LauncherConfig;
import com.free.client.gui.MainMenu;
import com.free.client.gui.Screen;
import com.free.client.manager.KeyManager;
import com.free.client.manager.ShaderProgramManager;
import com.free.client.manager.TextureManager;
import com.free.client.render.GameRenderer;
import com.free.client.render.VertextBuffer;
import com.free.common.ILogic;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL;

import static org.lwjgl.glfw.GLFW.*;
import static org.lwjgl.opengl.GL11.*;

public class Client extends Matrix4f implements ILogic {
    private final Window window;
    private final KeyManager keyManager = new KeyManager();
    private final ShaderProgramManager shaderProgramManager = new ShaderProgramManager();
    private final TextureManager textureManager = new TextureManager();
    private final LauncherConfig launcherConfig;
    private final GameRenderer gameRenderer;
    private Screen screen = new MainMenu();
    private Camera camera;

    public Client() {
        this.launcherConfig = new LauncherConfig();
        this.window = new Window(launcherConfig.getDefaultWidth(),launcherConfig.getDefaultHeight(),launcherConfig.getTitle(),launcherConfig.isV_SYNC(),launcherConfig.getMaxFPS());
        this.gameRenderer = new GameRenderer();
    }

    @Override
    public void init() {
        this.getWindow().init();
        this.camera = new Camera(90,0,128);
        this.getKeyManager().init();
        this.getShaderProgramManager().init();
        this.getTextureManager().init();
        this.getGameRenderer().init();
    }

    public void input() {
        this.getKeyManager().input();
    }

    @Override
    public void update() {
        this.getKeyManager().update();
        this.getShaderProgramManager().update();
        this.getTextureManager().update();
        this.getWindow().update();
        this.getGameRenderer().update();
    }

    @Override
    public void stop() {
        try {
            this.launcherConfig.stop();
            this.getKeyManager().stop();
            this.getShaderProgramManager().stop();
            this.getTextureManager().stop();
        } finally {
            this.getGameRenderer().stop();
            this.getWindow().stop();
        }
    }

    public void run() {
        init();

        double intervalTime = 0;
        double rintervalTime = 0;
        double startTime = glfwGetTime();
        double frame = 1/30.0;

        while (!glfwWindowShouldClose(this.getWindow().getHandler())) {
            glfwPollEvents();
            intervalTime += glfwGetTime() - startTime;
            rintervalTime += glfwGetTime() - startTime;
            startTime = glfwGetTime();

            int maxUpdates = 3;
            while (intervalTime >= frame && maxUpdates-- > 0) {
                input();
                update();
                intervalTime -= frame;
            }
            if (maxUpdates < 0) intervalTime = 0;

            while (rintervalTime >= this.getWindow().getMaxFps()) {
                glClear(GL_COLOR_BUFFER_BIT | GL_DEPTH_BUFFER_BIT);
                render();
                rintervalTime -= this.getWindow().getMaxFps();
                glfwSwapBuffers(this.window.getHandler());
            }
            if (!this.getWindow().isSwapInterval()) sync(startTime);
        }
        stop();
    }

    public void render() {
        this.getGameRenderer().render();
    }

    private void sync(double loopStartTime) {
        float loopSlot = 1f / 50;
        double endTime = loopStartTime + loopSlot;
        while(glfwGetTime() < endTime) {
            try {
                Thread.sleep(1);
            } catch (InterruptedException _) {}
        }
    }
    public Window getWindow() {
        return this.window;
    }

    public KeyManager getKeyManager() {
        return keyManager;
    }

    public GameRenderer getGameRenderer() {
        return gameRenderer;
    }

    public ShaderProgramManager getShaderProgramManager() {
        return shaderProgramManager;
    }

    public Screen getScreen() {
        return screen;
    }

    public void setScreen(@Nullable Screen screen) {
        if (screen == null) {
            //TBD
            screen = new MainMenu();
        }
        this.screen = screen;
    }

    public Camera getCamera() {
        return camera;
    }

    public TextureManager getTextureManager() {
        return textureManager;
    }
}
