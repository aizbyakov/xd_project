package com.andrei.izbiakov.prj.xd.scene;

import com.andrei.izbiakov.prj.xd.renderer.RendererEdge;
import com.andrei.izbiakov.prj.xd.renderer.RendererVertex;
import com.andrei.izbiakov.prj.xd.renderer.RendererVertexEmpty;
import com.andrei.izbiakov.prj.xd.renderer.RendererVertexFull;

import java.awt.*;

class Cube extends XdObject {

    Cube() {
        name = "Cube";
        vertices = new double[16][4];
        edges = new int[32][2];
        rendererVertex = new RendererVertex[vertices.length];
        rendererEdge = new RendererEdge[edges.length];

        final double half_edge = 1;

        vertices[0] = new double[]{-half_edge, -half_edge, half_edge, half_edge};
        vertices[1] = new double[]{half_edge, -half_edge, half_edge, half_edge};
        vertices[2] = new double[]{half_edge, half_edge, half_edge, half_edge};
        vertices[3] = new double[]{-half_edge, half_edge, half_edge, half_edge};

        vertices[4] = new double[]{-half_edge, -half_edge, -half_edge, half_edge};
        vertices[5] = new double[]{half_edge, -half_edge, -half_edge, half_edge};
        vertices[6] = new double[]{half_edge, half_edge, -half_edge, half_edge};
        vertices[7] = new double[]{-half_edge, half_edge, -half_edge, half_edge};

        //4d vertices
        vertices[8] = new double[]{-half_edge, -half_edge, half_edge, -half_edge};
        vertices[9] = new double[]{half_edge, -half_edge, half_edge, -half_edge};
        vertices[10] = new double[]{half_edge, half_edge, half_edge, -half_edge};
        vertices[11] = new double[]{-half_edge, half_edge, half_edge, -half_edge};

        vertices[12] = new double[]{-half_edge, -half_edge, -half_edge, -half_edge};
        vertices[13] = new double[]{half_edge, -half_edge, -half_edge, -half_edge};
        vertices[14] = new double[]{half_edge, half_edge, -half_edge, -half_edge};
        vertices[15] = new double[]{-half_edge, half_edge, -half_edge, -half_edge};


        edges[0] = new int[]{0, 1};
        edges[1] = new int[]{1, 2};
        edges[2] = new int[]{2, 3};
        edges[3] = new int[]{3, 0};

        edges[4] = new int[]{4, 5};
        edges[5] = new int[]{5, 6};
        edges[6] = new int[]{6, 7};
        edges[7] = new int[]{7, 4};

        edges[8] = new int[]{0, 4};
        edges[9] = new int[]{1, 5};
        edges[10] = new int[]{2, 6};
        edges[11] = new int[]{3, 7};

        //4d edges
        edges[12] = new int[]{0, 8};
        edges[13] = new int[]{1, 9};
        edges[14] = new int[]{2, 10};
        edges[15] = new int[]{3, 11};

        edges[16] = new int[]{4, 12};
        edges[17] = new int[]{5, 13};
        edges[18] = new int[]{6, 14};
        edges[19] = new int[]{7, 15};

        edges[20] = new int[]{8, 9};
        edges[21] = new int[]{9, 10};
        edges[22] = new int[]{10, 11};
        edges[23] = new int[]{11, 8};

        edges[24] = new int[]{12, 13};
        edges[25] = new int[]{13, 14};
        edges[26] = new int[]{14, 15};
        edges[27] = new int[]{15, 12};

        edges[28] = new int[]{8, 12};
        edges[29] = new int[]{9, 13};
        edges[30] = new int[]{10, 14};
        edges[31] = new int[]{11, 15};

        rendererVertex[0] = new RendererVertexFull(0x07, new Color(0x00, 0x00, 0xFF));
        rendererVertex[1] = new RendererVertexFull(0x07, new Color(0x00, 0x80, 0xFF));
        rendererVertex[2] = new RendererVertexFull(0x07, new Color(0x00, 0xFF, 0xFF));
        rendererVertex[3] = new RendererVertexFull(0x07, new Color(0x00, 0xC0, 0xFF));

        rendererVertex[4] = new RendererVertexFull(0x07, new Color(0xFF, 0x00, 0x00));
        rendererVertex[5] = new RendererVertexFull(0x07, new Color(0xFF, 0x80, 0x00));
        rendererVertex[6] = new RendererVertexFull(0x07, new Color(0xFF, 0xFF, 0x00));
        rendererVertex[7] = new RendererVertexFull(0x07, new Color(0xFF, 0xC0, 0x00));

        //4d vertices
        rendererVertex[8] = new RendererVertexEmpty(0x07, new Color(0x00, 0x00, 0xFF));
        rendererVertex[9] = new RendererVertexEmpty(0x07, new Color(0x00, 0x80, 0xFF));
        rendererVertex[10] = new RendererVertexEmpty(0x07, new Color(0x00, 0xFF, 0xFF));
        rendererVertex[11] = new RendererVertexEmpty(0x07, new Color(0x00, 0xC0, 0xFF));

        rendererVertex[12] = new RendererVertexEmpty(0x07, new Color(0xFF, 0x00, 0x00));
        rendererVertex[13] = new RendererVertexEmpty(0x07, new Color(0xFF, 0x80, 0x00));
        rendererVertex[14] = new RendererVertexEmpty(0x07, new Color(0xFF, 0xFF, 0x00));
        rendererVertex[15] = new RendererVertexEmpty(0x07, new Color(0xFF, 0xC0, 0x00));


        rendererEdge[0] = new RendererEdge(3, new Color(56, 56, 56), true);
        rendererEdge[1] = new RendererEdge(3, new Color(56, 56, 56), true);
        rendererEdge[2] = new RendererEdge(3, new Color(56, 56, 56), true);
        rendererEdge[3] = new RendererEdge(3, new Color(56, 56, 56), true);
        rendererEdge[4] = new RendererEdge(3, new Color(56, 56, 56), true);
        rendererEdge[5] = new RendererEdge(3, new Color(56, 56, 56), true);

        rendererEdge[6] = new RendererEdge(3, new Color(56, 56, 56), true);
        rendererEdge[7] = new RendererEdge(3, new Color(56, 56, 56), true);
        rendererEdge[8] = new RendererEdge(3, new Color(56, 56, 56), true);
        rendererEdge[9] = new RendererEdge(3, new Color(56, 56, 56), true);
        rendererEdge[10] = new RendererEdge(3, new Color(56, 56, 56), true);
        rendererEdge[11] = new RendererEdge(3, new Color(56, 56, 56), true);

        //4d edges
        rendererEdge[12] = new RendererEdge(3, new Color(56, 56, 56), false);
        rendererEdge[13] = new RendererEdge(3, new Color(56, 56, 56), false);
        rendererEdge[14] = new RendererEdge(3, new Color(56, 56, 56), false);
        rendererEdge[15] = new RendererEdge(3, new Color(56, 56, 56), false);
        rendererEdge[16] = new RendererEdge(3, new Color(56, 56, 56), false);
        rendererEdge[17] = new RendererEdge(3, new Color(56, 56, 56), false);
        rendererEdge[18] = new RendererEdge(3, new Color(56, 56, 56), false);
        rendererEdge[19] = new RendererEdge(3, new Color(56, 56, 56), false);
        rendererEdge[20] = new RendererEdge(3, new Color(56, 56, 56), false);
        rendererEdge[21] = new RendererEdge(3, new Color(56, 56, 56), false);
        rendererEdge[22] = new RendererEdge(3, new Color(56, 56, 56), false);
        rendererEdge[23] = new RendererEdge(3, new Color(56, 56, 56), false);
        rendererEdge[24] = new RendererEdge(3, new Color(56, 56, 56), false);
        rendererEdge[25] = new RendererEdge(3, new Color(56, 56, 56), false);
        rendererEdge[26] = new RendererEdge(3, new Color(56, 56, 56), false);
        rendererEdge[27] = new RendererEdge(3, new Color(56, 56, 56), false);
        rendererEdge[28] = new RendererEdge(3, new Color(56, 56, 56), false);
        rendererEdge[29] = new RendererEdge(3, new Color(56, 56, 56), false);
        rendererEdge[30] = new RendererEdge(3, new Color(56, 56, 56), false);
        rendererEdge[31] = new RendererEdge(3, new Color(56, 56, 56), false);
    }
}
