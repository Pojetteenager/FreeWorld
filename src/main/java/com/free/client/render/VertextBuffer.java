package com.free.client.render;

import com.free.client.Resource;
import org.lwjgl.system.MemoryUtil;

import java.nio.FloatBuffer;

import static org.lwjgl.opengl.GL30.*;

public class VertextBuffer {
    private final FloatBuffer floatBuffer;
    private final FloatBuffer uvFloatBuffer;
    private int vertexCount = 0;
    private final int vao;
    private final int vbo;
    private final int uvvbo;

    public VertextBuffer() {
        this.floatBuffer = MemoryUtil.memAllocFloat(4096*7);
        this.uvFloatBuffer = MemoryUtil.memAllocFloat(4096*2);
        this.vao = glGenVertexArrays();
        this.vbo = glGenBuffers();
        this.uvvbo = glGenBuffers();

        glBindVertexArray(this.vao);
        glBindBuffer(GL_ARRAY_BUFFER,this.vbo);
        glBufferData(GL_ARRAY_BUFFER, (long) 7*4096*Float.BYTES,GL_DYNAMIC_DRAW);
        glEnableVertexAttribArray(0);
        glVertexAttribPointer(0,3,GL_FLOAT,false,7*Float.BYTES,0);
        glEnableVertexAttribArray(1);
        glVertexAttribPointer(1, 4,GL_FLOAT,false,7*Float.BYTES,3*Float.BYTES);
        glBindBuffer(GL_ARRAY_BUFFER,0);
        glBindBuffer(GL_ARRAY_BUFFER,this.uvvbo);
        glBufferData(GL_ARRAY_BUFFER, (long) 2*4096*Float.BYTES,GL_DYNAMIC_DRAW);
        glEnableVertexAttribArray(2);
        glVertexAttribPointer(2, 2,GL_FLOAT,false,2*Float.BYTES,0);
        glBindBuffer(GL_ARRAY_BUFFER,0);
        glBindVertexArray(0);
    }

    public void begin() {
        this.floatBuffer.clear();
        this.uvFloatBuffer.clear();
        this.vertexCount = 0;
    }

    public void end() {
        if (this.vertexCount == 0) return;
        this.floatBuffer.flip();
        this.uvFloatBuffer.flip();
        glBindVertexArray(this.vao);
        glBindBuffer(GL_ARRAY_BUFFER,this.vbo);
        glBufferSubData(GL_ARRAY_BUFFER,0,this.floatBuffer);
        glBindBuffer(GL_ARRAY_BUFFER,this.uvvbo);
        glBufferSubData(GL_ARRAY_BUFFER,0,this.uvFloatBuffer);
        glDrawArrays(GL_TRIANGLES,0,this.vertexCount);
        glBindVertexArray(0);
    }

    public void vertex(float x,float y) {
        this.vertex(x,y,0.0f);
    }

    public void vertex(float x,float y,float u,float v) {
        this.vertex(x,y,0.0f,u,v);
    }

    public void vertex(float x,float y,float z) {
        this.vertex(x,y,z,1.0f,0,0);
    }

    public void vertex(float x,float y,float z,float u,float v) {
        this.vertex(x,y,z,1.0f,0,0,u,v);
    }

    public void vertex(float x,float y,float z,float r,float g,float b) {
        this.vertex(x,y,z,r,g,b,1.0f,0,0);
    }

    public void vertex(float x,float y,float z,float r,float g,float b,float u,float v) {
        this.vertex(x,y,z,r,g,b,1.0f,u,v);
    }

    public void vertex(float x,float y,float z,float r,float g,float b,float a,float u,float v) {
        this.floatBuffer.put(x).put(y).put(z).put(r).put(g).put(b).put(a);
        this.uvFloatBuffer.put(u).put(v);
        this.vertexCount++;
    }

    public void stop() {
        glDeleteBuffers(this.vbo);
        glDeleteVertexArrays(this.vao);
        MemoryUtil.memFree(this.floatBuffer);
    }
}
