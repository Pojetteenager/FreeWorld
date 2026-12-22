#version 330

in vec4 outRgba;

out vec4 fragColor;

uniform sampler2D textureID;

void main() {
    fragColor = outRgba;
}