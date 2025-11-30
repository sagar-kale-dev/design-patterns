package com.designpatterns.structural.bridge;

public class Pentagon extends Shape{
    Pentagon(Color color){
        super(color);
    }

    @Override
    public void applyColor() {
        System.out.println("Pentagon filled with color : ");
        this.color.applyColor();
    }
}
