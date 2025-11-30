package com.designpatterns.structural.composite;

import java.util.ArrayList;
import java.util.List;

//This is the composite
public class Drawing implements Shape {

    private List<Shape> shapes= new ArrayList<Shape>();

    @Override
    public void draw(String fillingColor) {
        for (Shape s: shapes){
            s.draw(fillingColor);
        }
    }

    public void add(Shape shape){
        this.shapes.add(shape);
    }

    public void clear(){
        this.shapes.clear();
    }
}
