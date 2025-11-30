package com.designpatterns.structural.composite;

public class Rectangle implements Shape{
    @Override
    public void draw(String fillingColor) {
        System.out.println("Drawing Rectangle with filling color - "+fillingColor);
    }
}
