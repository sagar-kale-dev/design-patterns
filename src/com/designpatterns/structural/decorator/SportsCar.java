package com.designpatterns.structural.decorator;

public class SportsCar extends CarDecorator{
    SportsCar(Car car) {
        super(car);
    }

    @Override
    public void assembleCar() {
        super.assembleCar();
        System.out.println("Modified sports car");
    }
}
