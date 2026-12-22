package com.free.server;

import com.free.common.ILogic;
import static org.lwjgl.glfw.GLFW.*;

public class Server implements ILogic {
    private ServerRunState runState = ServerRunState.ERROR;

    @Override
    public void init() {
        runState = ServerRunState.INIT;
    }

    @Override
    public void update() {

    }

    @Override
    public void stop() {
        runState = ServerRunState.STOP;
    }

    public void run() {
        init();
        runState = ServerRunState.RUN;

        double intervalTime = 0;
        double startTime = glfwGetTime();
        double frame = 1/30.0;

        while (runState == ServerRunState.RUN) {
            double loopStartTime = glfwGetTime();
            intervalTime += loopStartTime - startTime;
            startTime = loopStartTime;

            while (intervalTime >= frame) {
                update();
                intervalTime -= frame;
            }

            sync(loopStartTime);
        }
        stop();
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

    public ServerRunState getRunState() {
        return runState;
    }
}
