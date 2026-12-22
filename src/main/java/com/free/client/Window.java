package com.free.client;

import com.free.common.ILogic;
import org.lwjgl.glfw.GLFWErrorCallback;
import org.lwjgl.glfw.GLFWVidMode;
import org.lwjgl.opengl.GL;
import org.lwjgl.system.MemoryStack;

import java.nio.IntBuffer;
import java.util.Objects;

import static org.lwjgl.glfw.Callbacks.glfwFreeCallbacks;
import static org.lwjgl.glfw.GLFW.*;
import static org.lwjgl.opengl.GL30.*;

public class Window implements ILogic {
    private final long handler;
    private int width;
    private int height;
    private boolean swapInterval;
    private int maxFps;

    public Window(int width,int height,String title,boolean swapInterval,int maxFps) {
        this.width = width;
        this.height = height;
        this.maxFps = maxFps;

        GLFWErrorCallback.createPrint(System.err).set();

        if (!glfwInit()) {
            throw new IllegalStateException("Unable to initialize GLFW");
        }

        glfwDefaultWindowHints();
        glfwWindowHint(GLFW_VISIBLE,GLFW_TRUE);
        glfwWindowHint(GLFW_RESIZABLE,GLFW_TRUE);
        glfwWindowHint(GLFW_CONTEXT_VERSION_MAJOR, 3);
        glfwWindowHint(GLFW_CONTEXT_VERSION_MINOR, 3);
        glfwWindowHint(GLFW_OPENGL_PROFILE, GLFW_OPENGL_CORE_PROFILE);
        glfwWindowHint(GLFW_OPENGL_FORWARD_COMPAT, GLFW_TRUE);

        this.handler = glfwCreateWindow(width,height,title,0,0);
        if (this.handler == 0) {
            throw new RuntimeException("Failed to create the window");
        }

        try(MemoryStack stack = MemoryStack.stackPush()) {
            IntBuffer w = stack.mallocInt(1);
            IntBuffer h = stack.mallocInt(1);

            glfwGetWindowSize(getHandler(),w,h);

            GLFWVidMode vidMode = glfwGetVideoMode(glfwGetPrimaryMonitor());

            if (vidMode != null) {
                glfwSetWindowPos(getHandler(), (vidMode.width() - w.get(0)) / 2, (vidMode.height() - h.get(0)) / 2);
            }
        }

        glfwSetWindowSizeCallback(getHandler(),(id,w,h) -> {
            this.resizable(w,h);
        });

        glfwSetFramebufferSizeCallback(handler, (win, w, h) -> {
            this.width = w;
            this.height = h;
            glViewport(0, 0, w, h);
        });

        glfwMakeContextCurrent(getHandler());
        this.setSwapInterval(swapInterval);
        glfwShowWindow(getHandler());

        GL.createCapabilities();
    }

    @Override
    public void init() {
    }

    @Override
    public void update() {

    }

    @Override
    public void stop() {
        glfwFreeCallbacks(getHandler());
        glfwDestroyWindow(getHandler());

        glfwTerminate();
        Objects.requireNonNull(glfwSetErrorCallback(null)).free();
    }

    public long getHandler() {
        return handler;
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        glfwSetWindowSize(getHandler(),width,this.height);
        this.width = width;
    }

    public int getHeight() {
        return height;
    }

    public float getAspect() {
        return (float) this.width /this.height;
    }

    public void setHeight(int height) {
        glfwSetWindowSize(getHandler(),this.width,height);
        this.height = height;
    }

    public void setWindowSize(int width,int height) {
        glfwSetWindowSize(getHandler(),width,height);
        this.width = width;
        this.height = height;
    }

    public void resizable(int w,int h) {
        this.width = w;
        this.height = h;
    }

    public boolean isKeyDown(int keyCode) {
        return glfwGetKey(this.getHandler(),keyCode) == GLFW_PRESS;
    }

    public boolean isSwapInterval() {
        return swapInterval;
    }

    public void setSwapInterval(boolean swapInterval) {
        this.swapInterval = swapInterval;
        glfwSwapInterval(swapInterval ? 1 : 0);
    }

    public double getMaxFps() {
        return 1.0/maxFps;
    }

    public void setMaxFps(int maxFps) {
        this.maxFps = maxFps;
    }
}
