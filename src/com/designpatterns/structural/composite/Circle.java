package com.designpatterns.structural.composite;

public class Circle implements Shape{
    @Override
    public void draw(String fillingColor) {
        System.out.println("Drawing Circle with filling color - "+fillingColor);
    }
}
