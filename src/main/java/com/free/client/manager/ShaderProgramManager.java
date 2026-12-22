package com.free.client.manager;

import com.free.client.Resource;
import com.free.client.ResourceUtil;
import com.free.client.render.ShaderProgram;
import com.free.common.ILogic;

import javax.lang.model.type.NullType;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

public class ShaderProgramManager implements ILogic {
    private final Map<Resource, ShaderProgram> map = new HashMap<>();

    @Override
    public void init() {
        this.map.clear();
        this.loadOrReplace(ResourceUtil.of("screen"),(_) -> {
            ShaderProgram shaderProgram = new ShaderProgram();
            shaderProgram.link(ResourceUtil.getFileInJarAsString("assets/shader/launcher/screen.vert"),ResourceUtil.getFileInJarAsString("assets/shader/launcher/screen.frag"));
            shaderProgram.createUniform("textureID");
            return shaderProgram;
        });
        this.loadOrReplace(ResourceUtil.of("base"),(_) -> {
            ShaderProgram shaderProgram = new ShaderProgram();
            shaderProgram.link(ResourceUtil.getFileInJarAsString("assets/shader/launcher/base.vert"),ResourceUtil.getFileInJarAsString("assets/shader/launcher/base.frag"));
            shaderProgram.createUniform("projectingMatrix4f");
            shaderProgram.createUniform("cameraMatrix4f");
            return shaderProgram;
        });
    }

    @Override
    public void update() {
    }

    @Override
    public void stop() {
        this.map.forEach((r,s) -> {
            s.cleanup();
        });

        this.map.clear();
    }

    public void load(Resource resource, Function<NullType,ShaderProgram> function) {
        if (!this.map.containsKey(resource)) {
            this.map.put(resource,function.apply(null));
        }
    }

    public void loadOrReplace(Resource resource, Function<NullType,ShaderProgram> function) {
        if (this.map.containsKey(resource)) {
            this.map.get(resource).cleanup();
        }
        this.map.put(resource, function.apply(null));
    }

    public void unload(Resource resource) {
        if (this.map.containsKey(resource)) {
            this.map.get(resource).cleanup();
            this.map.remove(resource);
        }
    }

    public ShaderProgram get(Resource resource) {
        return map.get(resource);
    }
}
