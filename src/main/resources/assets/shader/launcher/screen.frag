#version 330

in vec4 outRgba;
in vec2 outUV;

out vec4 fragColor;

uniform sampler2D textureID;

void main() {
    fragColor = texture(textureID,outUV);
}