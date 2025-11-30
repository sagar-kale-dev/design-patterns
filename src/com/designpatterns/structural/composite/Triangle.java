package com.designpatterns.structural.composite;

public class Triangle implements Shape{
    @Override
    public void draw(String fillingColor) {
        System.out.println("Drawing Triangle with filling color - "+fillingColor);
    }
}
