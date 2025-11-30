package com.designpatterns.structural.bridge;


public class Triangle extends Shape {
    Triangle(Color color){
        super(color);
    }

    @Override
    public void applyColor() {
        System.out.println("Triangle filled with color : ");
        this.color.applyColor();
    }
}
