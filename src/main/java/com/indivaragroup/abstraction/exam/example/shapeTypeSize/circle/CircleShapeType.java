package com.indivaragroup.abstraction.exam.example.shapeTypeSize.circle;

import com.indivaragroup.abstraction.exam.example.shapeTypeSize.ShapeType;

public class CircleShapeType extends ShapeType {
    int circleSize;

    @Override
    public int getShapeSize()
    {
        return Math.abs(10) + circleSize;
    }
}
