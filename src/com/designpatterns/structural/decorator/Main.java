package com.designpatterns.structural.decorator;

public class Main {
    public static void main(String[] args) {
        SportsCar sportsCar = new SportsCar(new BasicCar());
        sportsCar.assembleCar();

        LuxryCar luxryCar = new LuxryCar(new BasicCar());
        luxryCar.assembleCar();
    }
}
