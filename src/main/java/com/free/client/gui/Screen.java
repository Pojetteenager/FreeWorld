package com.free.client.gui;

import com.free.client.Resource;
import com.free.client.render.IRender;
import com.free.client.render.RenderTypes;
import com.free.client.render.ShaderProgram;
import org.lwjgl.opengl.GL20;

public abstract class Screen implements IRender {
    @Override
    public RenderTypes.RenderType getRenderType() {
        return RenderTypes.SCREEN;
    }
}
