package com.designpatterns.creational.abstractfactory;

public abstract class Computer {
    public abstract String getRam();
    public abstract String getHdd();
    public abstract String getCpu();

    //OPTIONAL: Common method shared by all Computers
    @Override
    public String toString() {
        return "System Config is : HDD "+this.getHdd()+" - RAM " +this.getRam() + " - CPU "+this.getCpu() ;
    }
}
