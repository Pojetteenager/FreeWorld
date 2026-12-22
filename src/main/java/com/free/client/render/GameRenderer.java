package com.free.client.render;

import com.free.Man;
import com.free.client.manager.ShaderProgramManager;
import com.free.common.ILogic;

public class GameRenderer implements ILogic {
    private boolean isInGame;
    private VertextBuffer vertextBuffer;
    private final ShaderProgramManager shaderProgramManager = new ShaderProgramManager();

    @Override
    public void init() {
        this.setInGame(false);
        this.vertextBuffer = new VertextBuffer();
        this.getShaderProgramManager().init();
    }

    @Override
    public void update() {
        this.getShaderProgramManager().update();
    }

    @Override
    public void stop() {
        this.vertextBuffer.stop();
        this.getShaderProgramManager().stop();
    }

    public void render() {
        if (Man.whatCanIsay().getScreen() != null) {
            Man.whatCanIsay().getScreen().render(this.vertextBuffer);
        }
    }

    public boolean isInGame() {
        return isInGame;
    }

    public void setInGame(boolean inGame) {
        isInGame = inGame;
    }

    public ShaderProgramManager getShaderProgramManager() {
        return shaderProgramManager;
    }
}
