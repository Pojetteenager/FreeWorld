package com.free.client.manager;

import com.free.client.Resource;
import com.free.client.ResourceUtil;
import com.free.common.ILogic;
import org.lwjgl.stb.STBImage;
import org.lwjgl.system.MemoryStack;

import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.HashMap;

import static org.lwjgl.opengl.GL11.*;
import static org.lwjgl.opengl.GL11.GL_RGBA;
import static org.lwjgl.opengl.GL11.GL_TEXTURE_2D;
import static org.lwjgl.opengl.GL11.GL_UNPACK_ALIGNMENT;
import static org.lwjgl.opengl.GL11.GL_UNSIGNED_BYTE;
import static org.lwjgl.opengl.GL11.glPixelStorei;
import static org.lwjgl.opengl.GL11.glTexImage2D;
import static org.lwjgl.opengl.GL30C.glGenerateMipmap;

public class TextureManager implements ILogic {
    private HashMap<Resource,Integer> map = new HashMap<>();

    public int loadTextureInJar(Resource resource) {
        if (map.containsKey(resource)) {
            return map.get(resource);
        }

        try(MemoryStack stack = MemoryStack.stackPush()) {
            IntBuffer textureWidthBuffer = stack.mallocInt(1);
            IntBuffer textureHeightBuffer = stack.mallocInt(1);
            IntBuffer channal = stack.mallocInt(1);
            byte[] bytes = ResourceUtil.getFileInJarAsBytes(resource);
            ByteBuffer byteBuffer = stack.malloc(bytes.length);
            byteBuffer.put(bytes).flip();
            ByteBuffer pixels = STBImage.stbi_load_from_memory(byteBuffer,textureWidthBuffer,textureHeightBuffer,channal,STBImage.STBI_rgb_alpha);
            if (pixels == null) {
                throw new RuntimeException(STBImage.stbi_failure_reason());
            }

            int textureWidth = textureWidthBuffer.get();
            int textureHeight = textureHeightBuffer.get();

            int id = glGenTextures();
            glBindTexture(GL_TEXTURE_2D,id);
            glPixelStorei(GL_UNPACK_ALIGNMENT,1);
            glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MIN_FILTER, GL_NEAREST);
            glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MAG_FILTER, GL_NEAREST);
            glTexImage2D(GL_TEXTURE_2D,0,GL_RGBA,textureWidth,textureHeight,0,GL_RGBA,GL_UNSIGNED_BYTE,pixels);
            glGenerateMipmap(GL_TEXTURE_2D);
            STBImage.stbi_image_free(pixels);

            this.map.put(resource,id);
            return id;
        }
    }

    @Override
    public void init() {
        this.map.clear();
    }

    @Override
    public void update() {

    }

    @Override
    public void stop() {
        this.map.clear();
    }
}
