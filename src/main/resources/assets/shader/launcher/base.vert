#version 330

layout(location=0) in vec3 position;
layout(location=1) in vec4 rgba;

out vec4 outRgba;

uniform mat4 projectingMatrix4f;
uniform mat4 cameraMatrix4f;

void main() {
    gl_Position =  projectingMatrix4f * cameraMatrix4f * vec4(position,1.0);
    outRgba = rgba;
}