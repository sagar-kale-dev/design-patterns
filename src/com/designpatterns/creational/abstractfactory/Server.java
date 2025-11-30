package com.designpatterns.creational.abstractfactory;

public class Server extends Computer {
    private String hdd;
    private String ram;
    private String cpu;

    public Server(String hdd, String ram, String cpu){
        this.hdd = hdd;
        this.ram = ram;
        this.cpu = cpu;
    }

    @Override
    public String getRam() {
        return this.ram;
    }

    @Override
    public String getHdd() {
        return this.hdd;
    }

    @Override
    public String getCpu() {
        return this.cpu;
    }
}
