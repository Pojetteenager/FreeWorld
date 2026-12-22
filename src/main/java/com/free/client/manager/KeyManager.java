package com.free.client.manager;

import com.free.Man;
import com.free.client.Client;
import com.free.client.Resource;
import com.free.client.ResourceUtil;
import com.free.common.ILogic;

import java.util.HashMap;
import java.util.Map;
import static org.lwjgl.glfw.GLFW.*;

public class KeyManager implements ILogic {
    private final Map<Resource, Key> keyBindingMap = new HashMap<>();

    @Override
    public void init() {
        this.register(ResourceUtil.of("key_esc"), new KeyUse() {
            @Override
            public void use(Client client) {
                glfwSetWindowShouldClose(client.getWindow().getHandler(),true);
            }
        },GLFW_KEY_ESCAPE);
        this.register(ResourceUtil.of("key_s"), new KeyUse() {
            @Override
            public void use(Client client) {
                Man.whatCanIsay().getCamera().getPos().add(0,0,1);
            }
        },GLFW_KEY_S);
        this.register(ResourceUtil.of("key_w"), new KeyUse() {
            @Override
            public void use(Client client) {
                Man.whatCanIsay().getCamera().getPos().add(0,0,-1);
            }
        },GLFW_KEY_W);
    }

    public void input() {
        keyBindingMap.forEach((resource,key) -> {
            boolean isPress = true;
            for (int k : key.key) {
                if (!Man.whatCanIsay().getWindow().isKeyDown(k)) {
                    isPress = false;
                }
            }
            if (isPress) key.use().use(Man.whatCanIsay());
        });
    }

    @Override
    public void update() {
    }

    @Override
    public void stop() {
        keyBindingMap.clear();
    }

    public void register(Resource id, KeyUse use, int... key) {
        if (key.length == 0) {
            return;
        }
        this.keyBindingMap.put(id,new Key(id, use, key));
    }

    public void unregister(Resource id) {
        this.keyBindingMap.remove(id);
    }

    public record Key(Resource id, KeyUse use, int... key){}
    public abstract static class KeyUse {
        public abstract void use(Client client);
    }
}
