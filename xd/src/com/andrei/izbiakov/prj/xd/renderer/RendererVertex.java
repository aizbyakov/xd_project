package com.andrei.izbiakov.prj.xd.renderer;

import java.awt.*;

public abstract class RendererVertex {
    final int radius;
    final Color color;

    RendererVertex(int radius, Color color) {
        this.radius = radius;
        this.color = color;
    }

    public abstract void render(double[] vertex, Graphics graphics);
}
