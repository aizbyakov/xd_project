package com.andrei.izbiakov.prj.xd;

import com.andrei.izbiakov.prj.xd.renderer.RendererEdge;
import com.andrei.izbiakov.prj.xd.renderer.RendererVertex;
import com.andrei.izbiakov.prj.xd.renderer.RendererVertexEmpty;
import com.andrei.izbiakov.prj.xd.renderer.RendererVertexFull;
import com.andrei.izbiakov.prj.xd.scene.XdObject;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.UnknownFormatConversionException;

public abstract class XdJsonParser {
    @NotNull
    public static XdObject parse(File file) throws IOException {
        JSONObject jsonObject = new JSONObject(new String(Files.readAllBytes(file.toPath())));

        if (jsonObject.getInt("format_version") == 1) {
            return parseFormatVersion1(jsonObject);
        } else {
            throw new UnknownFormatConversionException("Unknown format version");
        }
    }

    private static XdObject parseFormatVersion1(JSONObject jsonObject) {
        XdObject xdObject = new XdObject();

        xdObject.name = jsonObject.getString("name");
        xdObject.description = jsonObject.getString("description");
        xdObject.dimensions = jsonObject.getInt("dimensions");
        xdObject.originShift = getJSONArrayAsDouble(jsonObject.getJSONArray("originShift"));

        JSONArray verticesJsonArray = jsonObject.getJSONArray("vertices");
        xdObject.vertices = new double[verticesJsonArray.length()][xdObject.dimensions];
        xdObject.rendererVertex = new RendererVertex[verticesJsonArray.length()];
        for (int i = 0; i < verticesJsonArray.length(); i++) {
            xdObject.vertices[i] = getJSONArrayAsDouble(verticesJsonArray.getJSONArray(i));
            xdObject.rendererVertex[i] = (Double.compare(xdObject.vertices[i][xdObject.vertices[i].length - 1], 0.0) == 0) ?
                    new RendererVertexFull(0x07, new Color(0x00, 0x00, 0xFF)) :
                    new RendererVertexEmpty(0x07, new Color(0xFF, 0x80, 0x00));
        }

        JSONArray edgesJsonArray = jsonObject.getJSONArray("edges");
        xdObject.edges = new int[edgesJsonArray.length()][2];
        xdObject.rendererEdge = new RendererEdge[edgesJsonArray.length()];
        for (int i = 0; i < edgesJsonArray.length(); i++) {
            xdObject.edges[i] = getJSONArrayAsInteger(edgesJsonArray.getJSONArray(i));

            int vertInd1 = xdObject.edges[i][0];
            int vertInd2 = xdObject.edges[i][1];
            double vert1W = xdObject.vertices[vertInd1][xdObject.vertices[vertInd1].length - 1];
            double vert2W = xdObject.vertices[vertInd2][xdObject.vertices[vertInd2].length - 1];

            xdObject.rendererEdge[i] = new RendererEdge(3, new Color(56, 56, 56),
                    (Double.compare(vert1W, 0.0) == 0) && (Double.compare(vert2W, 0.0) == 0));
        }

        //TODO Add object structure validation
        return xdObject;
    }

    private static double[] getJSONArrayAsDouble(JSONArray jsonArray) {
        double[] result = new double[jsonArray.length()];

        for (int i = 0; i < jsonArray.length(); i++) {
            result[i] = jsonArray.getDouble(i);
        }

        return result;
    }

    private static int[] getJSONArrayAsInteger(JSONArray jsonArray) {
        int[] result = new int[jsonArray.length()];

        for (int i = 0; i < jsonArray.length(); i++) {
            result[i] = jsonArray.getInt(i);
        }

        return result;
    }
}
