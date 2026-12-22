#version 330

layout(location=0) in vec3 position;
layout(location=1) in vec4 rgba;
layout(location=2) in vec2 uv;

out vec4 outRgba;
out vec2 outUV;

void main() {
    gl_Position = vec4(position,1.0);
    outRgba = rgba;
    outUV = uv;
}