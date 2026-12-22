package com.free.client.render;

import com.free.Man;
import com.free.client.Resource;
import com.free.client.ResourceUtil;
import com.free.client.manager.ShaderProgramManager;

public class RenderTypes {
    public static final RenderType SCREEN = new RenderType(ResourceUtil.of("screen"));

    public record RenderType(Resource resource) {
        public ShaderProgram getShaderProgram() {
            return Man.whatCanIsay().getShaderProgramManager().get(resource);
        }
    }
}
