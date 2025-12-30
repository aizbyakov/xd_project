package com.andrei.izbiakov.prj.xd.scene;

class Position {
    double shiftStepX;
    double shiftStepY;
    double shiftStepZ;

    double multiplier;
    double angelX;
    double angelY;
    double angelZ;
    double angelW;
    double shiftX;
    double shiftY;
    double shiftZ;

    final double[][] verticesProjection;

    Position(int verticesCount) {
        verticesProjection = new double[verticesCount][2];

        reset();
    }

    void reset() {
        multiplier = 100;

        shiftStepX = 1;
        shiftStepY = 1;
        shiftStepZ = 1;

        angelX = 0;
        angelY = 0;
        angelZ = 0;
        angelW = 0;

        shiftX = 0;
        shiftY = 0;
        shiftZ = 0;
    }
}
