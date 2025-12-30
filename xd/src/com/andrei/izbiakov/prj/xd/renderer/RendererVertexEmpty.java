package com.andrei.izbiakov.prj.xd.renderer;

import java.awt.*;

public class RendererVertexEmpty extends RendererVertex {
    public RendererVertexEmpty(int radius, Color color) {
        super(radius, color);
    }

    @Override
    public void render(double[] vertex, Graphics graphics) {
        graphics.setColor(color);

        int x = (int) Math.round(vertex[0] - (radius / 2D));
        int y = (int) Math.round(vertex[1] - (radius / 2D));

        graphics.drawOval(x, y, radius, radius);
    }
}
