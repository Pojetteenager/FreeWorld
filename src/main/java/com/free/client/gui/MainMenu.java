package com.free.client.gui;

import com.free.client.ResourceUtil;
import com.free.client.render.ShaderProgram;
import com.free.client.render.VertextBuffer;

public class MainMenu extends Screen {
    @Override
    public void render(VertextBuffer vertextBuffer, ShaderProgram shaderProgram) {
        vertextBuffer.begin();
        shaderProgram.bindTexture(ResourceUtil.of("texture/test.png"));
        vertextBuffer.vertex(0.5f,1,0,0);
        vertextBuffer.vertex(-1,1,1,0);
        vertextBuffer.vertex(-1,-1,1,1);
        vertextBuffer.end();
    }

    @Override
    public void init() {

    }

    @Override
    public void update() {

    }

    @Override
    public void stop() {

    }
}
