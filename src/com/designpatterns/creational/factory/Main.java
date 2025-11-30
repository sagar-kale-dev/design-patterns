package com.designpatterns.creational.factory;

public class Main {
    public static void main(String[] args) {
        Computer pc = ComputerFactory.getComputer("pc", "12GB","1TB", "i3");
        System.out.println(pc);

        Computer server = ComputerFactory.getComputer("server", "24GB","5TB", "i7");
        System.out.println(server);
    }
}
