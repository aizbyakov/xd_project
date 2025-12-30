package com.andrei.izbiakov.prj.xd.scene;

import com.andrei.izbiakov.prj.xd.renderer.RendererEdge;
import com.andrei.izbiakov.prj.xd.renderer.RendererVertex;

public class XdObject {
    public String name;
    public String description;
    public int dimensions;
    public double[][] vertices;
    public int[][] edges;
    public RendererVertex[] rendererVertex;
    public RendererEdge[] rendererEdge;
    public Position position;
    public double[] originShift;
}
