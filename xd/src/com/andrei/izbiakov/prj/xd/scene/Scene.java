package com.andrei.izbiakov.prj.xd.scene;

import com.andrei.izbiakov.prj.xd.engine.EngineCallback;
import com.andrei.izbiakov.prj.xd.geometry.Matrix;
import com.andrei.izbiakov.prj.xd.renderer.RendererEdge;
import com.andrei.izbiakov.prj.xd.renderer.RendererEngineCounts;
import com.andrei.izbiakov.prj.xd.renderer.RendererVertex;
import com.andrei.izbiakov.prj.xd.renderer.RendererVertexFull;

import java.awt.*;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferStrategy;
import java.util.ArrayList;
import java.util.List;

public class Scene implements EngineCallback {
    public static final Dimension SCENE_SIZE = new Dimension(1024, 768);

    private static final int BORDER = 100;
    private static final Dimension SCENE_HALF_SIZE = new Dimension(SCENE_SIZE.width / 2, SCENE_SIZE.height / 2);
    private static final double[] ORIGIN = new double[]{0, 0};

    private static final Color BACKGROUND_COLOR = new Color(128, 128, 128);
    private static final RendererEngineCounts RENDERER_ENGINE_COUNTS = new RendererEngineCounts(new Color(0x96, 0x00, 0x00), new Font(Font.SANS_SERIF, Font.BOLD, 14));
    private static final RendererVertex RENDERER_ORIGIN = new RendererVertexFull(3, Color.WHITE);

    private Canvas canvas;
    private int updatesCount = 0;
    private int framesCount = 0;

    private boolean isShowOrigin = true;
    private boolean isShowCounts = true;
    private double fov = 90;
    private double zShiftGlobal = 0;
    private double angelShift = 0.5;
    private double distanceToProjectionPlane = convertFovToDistanceToProjectionPlane(fov);

    private boolean isShowObject = true;
    private boolean isUpdateObjectRotationX = true;
    private boolean isUpdateObjectRotationY = true;
    private boolean isUpdateObjectRotationZ = true;
    private boolean isUpdateObjectRotationW = true;
    private boolean isUpdateObjectMoveX = true;
    private boolean isUpdateObjectMoveY = true;
    private boolean isUpdateObjectMoveZ = true;


    private final List<XdObject> objects = new ArrayList<>();
    private XdObject objectCurrent;

    public Scene() {
        XdObject object = new Cube();
        object.position = new Position(object.vertices.length);

        objects.add(object);

        object = new Tetrahedron();
        object.position = new Position(object.vertices.length);

        objects.add(object);

        objectCurrent = objects.get(0);
    }

    public void resetObject() {
        objectCurrent.position.reset();
    }

    public void addNewObject(XdObject xdObject) {
        xdObject.position = new Position(xdObject.vertices.length);

        objects.add(xdObject);

        objectCurrent = xdObject;
    }

    private static void render(Graphics2D graphics, double[][] vertices, int[][] edges, RendererVertex[] rendererVertices, RendererEdge[] rendererEdges) {
        for (int i = 0; i < edges.length; i++) {
            rendererEdges[i].render(graphics, vertices[edges[i][0]], vertices[edges[i][1]]);
        }

        for (int i = 0; i < vertices.length; i++) {
            rendererVertices[i].render(vertices[i], graphics);
        }
    }

    private static double convertFovToDistanceToProjectionPlane(double fov) {
        return SCENE_HALF_SIZE.width / Math.tan(Math.toRadians(fov / 2));
    }

    @Override
    public final void onUpdate() {
        onUpdatePosition(objectCurrent.position, angelShift);
        updateVertices(objectCurrent.vertices, objectCurrent.position, distanceToProjectionPlane, zShiftGlobal);
    }

    private void onUpdatePosition(Position position, double angelStep) {
        if (isUpdateObjectRotationX)
            position.angelX = ((position.angelX + angelStep) % 360);

        if (isUpdateObjectRotationY)
            position.angelY = ((position.angelY + angelStep) % 360);

        if (isUpdateObjectRotationZ)
            position.angelZ = ((position.angelZ + angelStep) % 360);

        if (isUpdateObjectRotationW)
            position.angelW = ((position.angelW + angelStep) % 360);

        if (isUpdateObjectMoveX) {
            if (position.shiftX > (SCENE_HALF_SIZE.width - BORDER) || position.shiftX < -(SCENE_HALF_SIZE.width - BORDER))
                position.shiftStepX = -position.shiftStepX;

            position.shiftX = position.shiftX + position.shiftStepX;
        }

        if (isUpdateObjectMoveY) {
            if (position.shiftY > (SCENE_HALF_SIZE.height - BORDER) || position.shiftY < -(SCENE_HALF_SIZE.height - BORDER))
                position.shiftStepY = -position.shiftStepY;

            position.shiftY = position.shiftY + position.shiftStepY;
        }

        if (isUpdateObjectMoveZ) {
            if (position.shiftZ > (SCENE_HALF_SIZE.height - BORDER) || position.shiftZ < -(SCENE_HALF_SIZE.height - BORDER))
                position.shiftStepZ = -position.shiftStepZ;

            position.shiftZ = position.shiftZ + position.shiftStepZ;
        }
    }

    private static final int baseDimension = 4;
    private static final double[] verticesBuffer1 = new double[baseDimension + 1];
    private static final double[] verticesBuffer2 = new double[baseDimension + 1];
    private static final double[][] shiftMatrix = new double[baseDimension + 1][baseDimension + 1];
    private static final double[][] rotationMatrixX = new double[baseDimension][baseDimension];
    private static final double[][] rotationMatrixY = new double[baseDimension][baseDimension];
    private static final double[][] rotationMatrixZ = new double[baseDimension][baseDimension];
    private static final double[][] rotationMatrixW = new double[baseDimension][baseDimension];
    private static final double[][] projectionMatrix4d = new double[baseDimension - 1][baseDimension];
    private static final double[][] projectionMatrix3d = new double[baseDimension - 2][baseDimension - 1];


    private static final double[][] rotationMatrixX90 = new double[baseDimension][baseDimension];

    private static void updateVertices(double[][] vertices, Position position, double distanceToProjectionPlane, double zShift) {
        Matrix.fillRotationMatrix(Matrix.Axis.X, position.angelX, rotationMatrixX);
        Matrix.fillRotationMatrix(Matrix.Axis.Y, position.angelY, rotationMatrixY);
        Matrix.fillRotationMatrix(Matrix.Axis.Z, position.angelZ, rotationMatrixZ);
        Matrix.fillRotationMatrix(Matrix.Axis.W, position.angelW, rotationMatrixW);

        Matrix.fillRotationMatrix(Matrix.Axis.X, 90, rotationMatrixX90);

        Matrix.fillShiftMatrix(position.shiftX, position.shiftY, position.shiftZ + zShift, shiftMatrix);

        for (int i = 0; i < vertices.length; i++) {
            Matrix.matrixToVectorMultiplication(rotationMatrixX, vertices[i], baseDimension, verticesBuffer1);
            Matrix.matrixToVectorMultiplication(rotationMatrixY, verticesBuffer1, baseDimension, verticesBuffer2);
            Matrix.matrixToVectorMultiplication(rotationMatrixZ, verticesBuffer2, baseDimension, verticesBuffer1);
            Matrix.matrixToVectorMultiplication(rotationMatrixW, verticesBuffer1, baseDimension, verticesBuffer2);

            Matrix.vectorToScalarMultiplication(verticesBuffer2, position.multiplier, baseDimension, verticesBuffer1);

            verticesBuffer1[baseDimension] = 1;
            Matrix.matrixToVectorMultiplication(shiftMatrix, verticesBuffer1, baseDimension + 1, verticesBuffer2);


            Matrix.fillProjectionMatrix(baseDimension, distanceToProjectionPlane / (distanceToProjectionPlane + verticesBuffer2[baseDimension - 1]), projectionMatrix4d);
            Matrix.matrixToVectorMultiplication(projectionMatrix4d, verticesBuffer2, baseDimension - 1, verticesBuffer1);

            Matrix.matrixToVectorMultiplication(rotationMatrixX90, verticesBuffer1, baseDimension - 1, verticesBuffer2);

            Matrix.fillProjectionMatrix(baseDimension - 1, distanceToProjectionPlane / (distanceToProjectionPlane + verticesBuffer2[baseDimension - 2]), projectionMatrix3d);
            Matrix.matrixToVectorMultiplication(projectionMatrix3d, verticesBuffer2, baseDimension - 2, position.verticesProjection[i]);
        }
    }

    @Override
    public final void onRender() {
        BufferStrategy bufferStrategy = canvas.getBufferStrategy();

        if (bufferStrategy == null) {
            canvas.createBufferStrategy(2);
            return;
        }

        Graphics2D graphics = (Graphics2D) bufferStrategy.getDrawGraphics();

        try {
            graphics.setColor(BACKGROUND_COLOR);

            graphics.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());

            AffineTransform affineTransform = graphics.getTransform();

            graphics.translate(SCENE_HALF_SIZE.width, SCENE_HALF_SIZE.height);

            if (isShowObject)
                render(graphics, objectCurrent.position.verticesProjection, objectCurrent.edges, objectCurrent.rendererVertex, objectCurrent.rendererEdge);

            if (isShowOrigin)
                RENDERER_ORIGIN.render(ORIGIN, graphics);

            graphics.setTransform(affineTransform);

            if (isShowCounts)
                RENDERER_ENGINE_COUNTS.render(updatesCount, framesCount, graphics);
        } finally {
            graphics.dispose();

            bufferStrategy.show();
        }
    }

    @Override
    public final void setUpdateCounter(int count) {
        updatesCount = count;
    }

    @Override
    public final void setFramesCounter(int count) {
        framesCount = count;
    }

    public final void setCanvas(Canvas canvas) {
        this.canvas = canvas;
    }

    public final boolean isShowOrigin() {
        return isShowOrigin;
    }

    public final void setShowOrigin(boolean showOrigin) {
        isShowOrigin = showOrigin;
    }

    public final boolean isShowCounts() {
        return isShowCounts;
    }

    public final void setShowCounts(boolean showCounts) {
        isShowCounts = showCounts;
    }

    public final boolean isShowObject() {
        return isShowObject;
    }

    public final void setShowObject(boolean showObject) {
        isShowObject = showObject;
    }

    public final boolean isUpdateObjectRotationX() {
        return isUpdateObjectRotationX;
    }

    public final void setUpdateObjectRotationX(boolean updateObjectRotationX) {
        isUpdateObjectRotationX = updateObjectRotationX;
    }

    public final boolean isUpdateObjectRotationY() {
        return isUpdateObjectRotationY;
    }

    public final void setUpdateObjectRotationY(boolean updateObjectRotationY) {
        isUpdateObjectRotationY = updateObjectRotationY;
    }

    public final boolean isUpdateObjectRotationZ() {
        return isUpdateObjectRotationZ;
    }

    public final void setUpdateObjectRotationZ(boolean updateObjectRotationZ) {
        isUpdateObjectRotationZ = updateObjectRotationZ;
    }

    public final boolean isUpdateObjectRotationW() {
        return isUpdateObjectRotationW;
    }

    public final void setUpdateObjectRotationW(boolean updateObjectRotationW) {
        isUpdateObjectRotationW = updateObjectRotationW;
    }

    public final boolean isUpdateObjectMoveX() {
        return isUpdateObjectMoveX;
    }

    public final void setUpdateObjectMoveX(boolean updateObjectMoveX) {
        isUpdateObjectMoveX = updateObjectMoveX;
    }

    public final boolean isUpdateObjectMoveY() {
        return isUpdateObjectMoveY;
    }

    public final void setUpdateObjectMoveY(boolean updateObjectMoveY) {
        isUpdateObjectMoveY = updateObjectMoveY;
    }

    public final boolean isUpdateObjectMoveZ() {
        return isUpdateObjectMoveZ;
    }

    public final void setUpdateObjectMoveZ(boolean updateObjectMoveZ) {
        isUpdateObjectMoveZ = updateObjectMoveZ;
    }

    public final double getCubeMultiplier() {
        return objectCurrent.position.multiplier;
    }

    public final double getTetrahedronMultiplier() {
        return objectCurrent.position.multiplier;
    }

    public final void setTetrahedronMultiplier(double tetrahedronMultiplier) {
        this.objectCurrent.position.multiplier = tetrahedronMultiplier;
    }

    public final double getFov() {
        return fov;
    }

    public final void setFov(double fov) {
        this.fov = fov;
        this.distanceToProjectionPlane = convertFovToDistanceToProjectionPlane(fov);
    }

    public final double getzShiftGlobal() {
        return zShiftGlobal;
    }

    public final void setzShiftGlobal(double zShiftGlobal) {
        this.zShiftGlobal = zShiftGlobal;
    }

    public final double getAngelShift() {
        return angelShift;
    }

    public final void setAngelShift(double angelShift) {
        this.angelShift = angelShift;
    }

    public final double getDistanceToProjectionPlane() {
        return distanceToProjectionPlane;
    }
}
