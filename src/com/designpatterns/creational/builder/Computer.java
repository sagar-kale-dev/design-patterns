package com.designpatterns.creational.builder;

public class Computer {
    private String hdd;
    private String ram;

    //Optional
    private boolean isGraphicsEnable;
    private boolean isBluetoothEnable;

    private Computer(ComputerBuilder builder){
        this.hdd = builder.hdd;
        this.ram = builder.ram;
        this.isGraphicsEnable = builder.isGraphicsEnable;
        this.isBluetoothEnable = builder.isBluetoothEnable;
    }

    public String getHdd() {
        return hdd;
    }

    public String getRam() {
        return ram;
    }

    public boolean isGraphicsEnable() {
        return isGraphicsEnable;
    }

    public boolean isBluetoothEnable() {
        return isBluetoothEnable;
    }

    public static class ComputerBuilder{
        private String hdd;
        private String ram;

        //Optional
        private boolean isGraphicsEnable;
        private boolean isBluetoothEnable;

        public ComputerBuilder(String hdd, String ram){
            this.hdd = hdd;
            this.ram = ram;
        }

        public ComputerBuilder setGraphicsEnable(boolean graphicsEnable) {
            this.isGraphicsEnable = graphicsEnable;
            return this;
        }

        public ComputerBuilder setBluetoothEnable(boolean bluetoothEnable) {
            this.isBluetoothEnable = bluetoothEnable;
            return this;
        }

        public Computer build(){
            return new Computer(this);
        }
    }
}
