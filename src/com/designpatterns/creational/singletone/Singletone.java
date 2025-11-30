package com.designpatterns.creational.singletone;

public class Singletone {
    private static Singletone singletoneInstace = null;

    private Singletone(){
    }

    public static Singletone getInstance(){
        if(singletoneInstace == null){
            singletoneInstace = new Singletone();
        }

        return singletoneInstace;
    }
}
