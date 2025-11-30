package com.designpatterns.creational.abstractfactory;


public class Main {
    public static void main(String[] args) {
        ComputerAbstractFactory pcFactory = new PCFactory("1TB", "12GB", "i3");
        Computer pc = ComputerFactory.getComputer(pcFactory);

        ComputerAbstractFactory serverFactory = new ServerFactory("5TB","24GB", "i7");
        Computer server = ComputerFactory.getComputer(serverFactory);

        System.out.println(pc);
        System.out.println(server);
    }
}
