package com.designpatterns.structural.composite;

public class Main {
    public static void main(String[] args) {
        Circle circle1 = new Circle();
        Circle circle2 = new Circle();

        Rectangle rectangle1 = new Rectangle();
        Rectangle rectangle2 = new Rectangle();

        Triangle triangle1 = new Triangle();
        Triangle triangle2 = new Triangle();

        Drawing drawing = new Drawing();
        drawing.add(circle1);
        drawing.add(rectangle1);
        drawing.add(triangle1);
        drawing.draw("Red");

        drawing.clear();

        drawing.add(circle2);
        drawing.add(rectangle2);
        drawing.add(triangle2);
        drawing.draw("Blue");
    }
}
