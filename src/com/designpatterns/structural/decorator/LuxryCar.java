package com.designpatterns.structural.decorator;

public class LuxryCar extends CarDecorator{
    LuxryCar(Car car) {
        super(car);
    }

    @Override
    public void assembleCar() {
        super.assembleCar();
        System.out.println("Modified luxury car");
    }
}
