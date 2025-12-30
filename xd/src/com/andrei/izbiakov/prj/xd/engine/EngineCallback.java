package com.andrei.izbiakov.prj.xd.engine;

public interface EngineCallback {
    void onUpdate();

    void onRender();

    void setUpdateCounter(int count);

    void setFramesCounter(int count);
}
