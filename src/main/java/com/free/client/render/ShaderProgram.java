package com.free.client.render;

import com.free.Man;
import com.free.client.Resource;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryStack;

import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.HashMap;
import java.util.Map;

import static org.lwjgl.opengl.GL11.GL_TEXTURE_2D;
import static org.lwjgl.opengl.GL11.glBindTexture;
import static org.lwjgl.opengl.GL13.GL_TEXTURE0;
import static org.lwjgl.opengl.GL13.glActiveTexture;
import static org.lwjgl.opengl.GL20.*;

public class ShaderProgram {
    private final int programId;
    private int vertexShaderId;
    private int fragmentShaderId;
    private final Map<String,Integer> uniforms = new HashMap<>();

    public ShaderProgram() {
        this.programId = glCreateProgram();
        if (programId == 0) {
            throw new RuntimeException("Could not create shader program");
        }
    }

    public void createVertexShader(String shaderCode) {
        this.vertexShaderId = createShader(shaderCode,GL_VERTEX_SHADER);
    }

    public void createProgramShader(String shaderCode) {
        this.fragmentShaderId = createShader(shaderCode,GL_FRAGMENT_SHADER);
    }

    private int createShader(String shaderCode,int shaderType) {
        int shaderId = glCreateShader(shaderType);
        if (shaderId == 0) {
            throw new RuntimeException("Could not create shader. Type : " + shaderType + ".Code : " + shaderCode);
        }

        glShaderSource(shaderId,shaderCode);
        glCompileShader(shaderId);

        if (glGetShaderi(shaderId,GL_COMPILE_STATUS) == 0) {
            throw new RuntimeException("Error compiling Shader code: " + glGetShaderInfoLog(shaderId, 1024));
        }

        glAttachShader(programId,shaderId);

        return shaderId;
    }

    public void link(String vertexShaderCode,String programShaderCode) {
        createVertexShader(vertexShaderCode);
        createProgramShader(programShaderCode);
        link();
    }

    public void link() {
        glLinkProgram(programId);
        if (glGetProgrami(programId, GL_LINK_STATUS) == 0) {
            throw new RuntimeException("Error linking Shader code: " + glGetProgramInfoLog(programId, 1024));
        }

        if (vertexShaderId != 0) {
            glDetachShader(programId, vertexShaderId);
        }
        if (fragmentShaderId != 0) {
            glDetachShader(programId, fragmentShaderId);
        }

        glValidateProgram(programId);
        if (glGetProgrami(programId, GL_VALIDATE_STATUS) == 0) {
            System.err.println("Warning validating Shader code: " + glGetProgramInfoLog(programId, 1024));
        }
    }

    public void createUniform(String uniform) {
        int uniformLocation = glGetUniformLocation(this.programId,uniform);
        if (uniformLocation < 0) {
            throw new RuntimeException("Could not find uniform : " + uniform + "\nLocation : " + uniformLocation);
        }
        this.uniforms.put(uniform,uniformLocation);
    }

    public void setUniform(String uniform, Matrix4f matrix4f) {
        try(MemoryStack stack = MemoryStack.stackPush()) {
            FloatBuffer buffer = stack.mallocFloat(16);
            matrix4f.get(buffer);
            glUniformMatrix4fv(uniforms.get(uniform),false,buffer);
        }
    }

    public void setUniform(String uniform, int value) {
        glUniform1i(uniforms.get(uniform),value);
    }

    public void bind() {
        glUseProgram(programId);
    }

    public void unbind() {
        glUseProgram(0);
    }

    public void cleanup() {
        unbind();
        if (programId != 0) {
            glDeleteProgram(programId);
        }
    }

    public int getProgramId() {
        return programId;
    }

    public void bindTexture(Resource resource) {
        int textureId = Man.whatCanIsay().getTextureManager().loadTextureInJar(resource);
        glActiveTexture(GL_TEXTURE0);
        glBindTexture(GL_TEXTURE_2D, textureId);
        setUniform("textureID", 0);
    }
}
