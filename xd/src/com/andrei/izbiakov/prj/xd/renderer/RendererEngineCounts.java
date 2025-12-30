package com.andrei.izbiakov.prj.xd.renderer;

import java.awt.*;

public class RendererEngineCounts {
    private final Color color;
    private final Font font;

    public RendererEngineCounts(Color color, Font font) {
        this.color = color;
        this.font = font;
    }

    public void render(int updates, int frames, Graphics graphics) {
        graphics.setColor(color);
        graphics.setFont(font);

        FontMetrics fontMetrics = graphics.getFontMetrics();

        graphics.drawString("Updates: " + String.valueOf(updates), 5, fontMetrics.getHeight());
        graphics.drawString("Frames: " + String.valueOf(frames), 5, fontMetrics.getHeight() * 2 + 10);
    }
}
