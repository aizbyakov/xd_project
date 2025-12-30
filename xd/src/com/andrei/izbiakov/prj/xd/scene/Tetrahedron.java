package com.andrei.izbiakov.prj.xd.scene;

import com.andrei.izbiakov.prj.xd.renderer.RendererEdge;
import com.andrei.izbiakov.prj.xd.renderer.RendererVertex;
import com.andrei.izbiakov.prj.xd.renderer.RendererVertexEmpty;
import com.andrei.izbiakov.prj.xd.renderer.RendererVertexFull;

import java.awt.*;

class Tetrahedron extends XdObject {

    Tetrahedron() {
        name = "Tetrahedron";
        vertices = new double[5][3];
        edges = new int[10][2];

        rendererVertex = new RendererVertex[vertices.length];
        rendererEdge = new RendererEdge[edges.length];

        final double half_edge = 1;

        vertices[0] = new double[]{half_edge, half_edge, half_edge, 0};
        vertices[1] = new double[]{-half_edge, -half_edge, half_edge, 0};
        vertices[2] = new double[]{-half_edge, half_edge, -half_edge, 0};
        vertices[3] = new double[]{half_edge, -half_edge, -half_edge, 0};
        //4d vertex
        vertices[4] = new double[]{0, 0, 0, 2.236};


        edges[0] = new int[]{0, 1};
        edges[1] = new int[]{1, 2};
        edges[2] = new int[]{2, 3};

        edges[3] = new int[]{3, 0};
        edges[4] = new int[]{3, 1};
        edges[5] = new int[]{0, 2};

        //4d edges
        edges[6] = new int[]{4, 0};
        edges[7] = new int[]{4, 1};
        edges[8] = new int[]{4, 2};
        edges[9] = new int[]{4, 3};


        rendererVertex[0] = new RendererVertexFull(0x07, new Color(0x00, 0xFF, 0xFF));
        rendererVertex[1] = new RendererVertexFull(0x07, new Color(0x00, 0x00, 0xFF));
        rendererVertex[2] = new RendererVertexFull(0x07, new Color(0xFF, 0xC0, 0x00));
        rendererVertex[3] = new RendererVertexFull(0x07, new Color(0xFF, 0x80, 0x00));
        //4d vertex
        rendererVertex[4] = new RendererVertexEmpty(0x07, new Color(0xFF, 0x80, 0x00));


        rendererEdge[0] = new RendererEdge(3, new Color(56, 56, 56), true);
        rendererEdge[1] = new RendererEdge(3, new Color(56, 56, 56), true);
        rendererEdge[2] = new RendererEdge(3, new Color(56, 56, 56), true);
        rendererEdge[3] = new RendererEdge(3, new Color(56, 56, 56), true);
        rendererEdge[4] = new RendererEdge(3, new Color(56, 56, 56), true);
        rendererEdge[5] = new RendererEdge(3, new Color(56, 56, 56), true);
        //4d edges
        rendererEdge[6] = new RendererEdge(3, new Color(56, 56, 56), false);
        rendererEdge[7] = new RendererEdge(3, new Color(56, 56, 56), false);
        rendererEdge[8] = new RendererEdge(3, new Color(56, 56, 56), false);
        rendererEdge[9] = new RendererEdge(3, new Color(56, 56, 56), false);
    }
}
