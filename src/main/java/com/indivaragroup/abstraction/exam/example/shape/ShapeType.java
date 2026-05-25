package com.indivaragroup.abstraction.exam.example.shape;

abstract public class ShapeType {
    String shapeType;
    int size;

    public abstract int getTotalShapeTypeSize();

    void printINfo() {
        System.out.println("SIZE SHAPE FOR TYPE === " + shapeType);
    }

}
