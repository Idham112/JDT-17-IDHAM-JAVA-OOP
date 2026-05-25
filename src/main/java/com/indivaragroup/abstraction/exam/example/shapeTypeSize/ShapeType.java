package com.indivaragroup.abstraction.exam.example.shapeTypeSize;

public abstract class ShapeType {
    String shapeType;
    int shapeSize;

    public abstract int getShapeSize();

        void printInfo(){
            System.out.println("Shape Type : " + shapeType);
            System.out.println("Shape Size : " + shapeSize);
        }

}
