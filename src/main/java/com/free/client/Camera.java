package com.free.client;

import com.free.Man;
import com.free.common.ILogic;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class Camera implements ILogic {
    private final Vector3f pos = new Vector3f();
    private final Vector3f rotation = new Vector3f();
    private final Vector3f cameraViewScale = new Vector3f(1.0f,1.0f,1.0f);
    private final float fov;
    private final float viewNear;
    private final float viewFar;
    private final Matrix4f projectingMatrix4f;
    private final Matrix4f cameraMatrix4f;

    public Camera(float fov, float viewNear, float viewFar) {
        this.fov = (float) Math.toRadians(fov);
        this.viewNear = viewNear;
        this.viewFar = viewFar;
        this.projectingMatrix4f = new Matrix4f();
        this.cameraMatrix4f = new Matrix4f();
    }

    @Override
    public void init() {
    }

    @Override
    public void update() {
    }

    @Override
    public void stop() {
    }

    public Vector3f getPos() {
        return pos;
    }

    public Vector3f getRotation() {
        return rotation;
    }

    public Matrix4f getProjectingMatrix4f() {
        return projectingMatrix4f.identity().perspective(this.fov, Man.whatCanIsay().getWindow().getAspect(),viewNear,viewFar);
    }

    public Matrix4f getCameraMatrix4f() {
        return cameraMatrix4f.identity().translate(this.pos).rotateXYZ(this.rotation).scale(this.cameraViewScale).invert();
    }
}
