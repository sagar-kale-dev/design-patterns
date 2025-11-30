package com.designpatterns.creational.builder;

public class Main {
    public static void main(String[] args) {
        Computer computer = new Computer.ComputerBuilder("1TB", "21GB")
                                        .setBluetoothEnable(true)
                                        .setGraphicsEnable(true)
                                        .build();

        System.out.println(computer.getHdd()+" - "+computer.getRam()+" - "+computer.isBluetoothEnable()+" - "+computer.isGraphicsEnable());
    }
}
