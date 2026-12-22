package com.free.client.render;

import com.free.common.ILogic;

public interface IRender extends ILogic {
    default void render(VertextBuffer vertextBuffer) {
        ShaderProgram shaderProgram = getRenderType().getShaderProgram();

        shaderProgram.bind();

        render(vertextBuffer,shaderProgram);

        shaderProgram.unbind();
    }

    void render(VertextBuffer vertextBuffer,ShaderProgram shaderProgram);
    RenderTypes.RenderType getRenderType();
}
