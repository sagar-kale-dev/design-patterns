package com.designpatterns.structural.decorator;

public class BasicCar implements Car{
    @Override
    public void assembleCar() {
        System.out.println("Basic car assembled");
    }
}
