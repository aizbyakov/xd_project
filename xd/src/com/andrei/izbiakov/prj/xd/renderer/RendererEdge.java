package com.andrei.izbiakov.prj.xd.renderer;

import java.awt.*;

public class RendererEdge {
    private final Color color;
    private final Stroke stroke;

    public RendererEdge(float thick, Color color, boolean solid) {
        this.color = color;

        if (solid)
            this.stroke = new BasicStroke(thick);
        else
            this.stroke = new BasicStroke(thick, BasicStroke.CAP_SQUARE, BasicStroke.JOIN_MITER, 10.0f, new float[] {10, 10}, 0.0f);
    }

    public void render(Graphics2D graphics, double[] vertex1, double[] vertex2) {
        graphics.setColor(color);

        int x1 = (int) Math.round(vertex1[0]);
        int y1 = (int) Math.round(vertex1[1]);

        int x2 = (int) Math.round(vertex2[0]);
        int y2 = (int) Math.round(vertex2[1]);

        graphics.setStroke(stroke);
        graphics.drawLine(x1, y1, x2, y2);
    }
}
