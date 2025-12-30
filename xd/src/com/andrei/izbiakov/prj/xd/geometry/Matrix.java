package com.andrei.izbiakov.prj.xd.geometry;

public class Matrix {
    public static double[][] matrixProjectionOrthographic = {
            {1, 0, 0},
            {0, 1, 0}
    };

    public static double[][] matrixProjectionOrthographic4d = {
            {1, 0, 0, 0},
            {0, 1, 0, 0},
            {0, 0, 1, 0}
    };

    public static void matrixToVectorMultiplication(double[][] matrix, double[] vector, int size, double[] result) {
        if (matrix[0].length < size)
            throw new IllegalArgumentException("Matrix columns number incorrect");

        if (vector.length < size)
            throw new IllegalArgumentException("Vector length number incorrect");

        if (result.length < size)
            throw new IllegalArgumentException("Result length number incorrect");

        for (int r = 0; r < size; r++) {
            double sum = 0;

            for (int c = 0; c < size; c++) {
                sum += matrix[r][c] * vector[c];
            }

            result[r] = sum;
        }
    }

    public static void fillRotationMatrix(Axis axis, double angel, double[][] matrix) {
        angel = Math.toRadians(angel);

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++)
                switch (axis) {
                    case X:
                        if (i == 1 && j == 1)
                            matrix[i][j] = Math.cos(angel);
                        else
                        if (i == 2 && j == 2)
                            matrix[i][j] = Math.cos(angel);
                        else
                        if (i == 1 && j == 2)
                            matrix[i][j] = -Math.sin(angel);
                        else
                        if (i == 2 && j == 1)
                            matrix[i][j] = Math.sin(angel);
                        else
                        if (i == j)
                            matrix[i][j] = 1;
                        else
                            matrix[i][j] = 0;
                        break;
                    case Y:
                        if (i == 0 && j == 0)
                            matrix[i][j] = Math.cos(angel);
                        else
                        if (i == 2 && j == 2)
                            matrix[i][j] = Math.cos(angel);
                        else
                        if (i == 0 && j == 2)
                            matrix[i][j] = Math.sin(angel);
                        else
                        if (i == 2 && j == 0)
                            matrix[i][j] = -Math.sin(angel);
                        else
                        if (i == j)
                            matrix[i][j] = 1;
                        else
                            matrix[i][j] = 0;
                        break;
                    case Z:
                        if (i == 0 && j == 0)
                            matrix[i][j] = Math.cos(angel);
                        else
                        if (i == 1 && j == 1)
                            matrix[i][j] = Math.cos(angel);
                        else
                        if (i == 0 && j == 1)
                            matrix[i][j] = -Math.sin(angel);
                        else
                        if (i == 1 && j == 0)
                            matrix[i][j] = Math.sin(angel);
                        else
                        if (i == j)
                            matrix[i][j] = 1;
                        else
                            matrix[i][j] = 0;
                        break;
                    case W:
                        if (i == 2 && j == 2)
                            matrix[i][j] = Math.cos(angel);
                        else
                        if (i == 3 && j == 3)
                            matrix[i][j] = Math.cos(angel);
                        else
                        if (i == 2 && j == 3)
                            matrix[i][j] = -Math.sin(angel);
                        else
                        if (i == 3 && j == 2)
                            matrix[i][j] = Math.sin(angel);
                        else
                        if (i == j)
                            matrix[i][j] = 1;
                        else
                            matrix[i][j] = 0;
                        break;
                    default:
                        throw new IllegalArgumentException("Illegal Axis");
                }
        }
    }

    public static void fillShiftMatrix(double shiftX, double shiftY, double shiftZ, double[][] result) {
        for (int i = 0; i < result.length; i++) {
            for (int j = 0; j < result[i].length; j++) {
                result[i][j] = (i == j) ? 1 : 0;

                if (j == result[i].length - 1) {
                    if (i == 0) result[i][j] = shiftX;
                    if (i == 1) result[i][j] = shiftY;
                    if (i == 2) result[i][j] = shiftZ;
                }
            }
        }
    }

    public static void vectorToScalarMultiplication(double[] vector, double multiplier, int size, double[] result) {
        if (vector.length < size)
            throw new IllegalArgumentException("Vector length incorrect");

        if (result.length < size)
            throw new IllegalArgumentException("Result length incorrect");

        for (int i = 0; i < size; i++) {
            result[i] = vector[i] * multiplier;
        }
    }

    public static void fillProjectionMatrix(int dimension, double projectionValue, double[][] result) {
        for (int i = 0; i < dimension - 1; i++) {
            for (int j = 0; j < dimension; j++) {
                result[i][j] = (i == j ? projectionValue : 0);
            }
        }

    }

    public enum Axis {
        X,
        Y,
        Z,
        W
    }
}
