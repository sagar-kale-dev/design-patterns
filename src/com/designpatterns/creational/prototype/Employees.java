package com.designpatterns.creational.prototype;

import java.util.ArrayList;

public class Employees implements Cloneable{

    private ArrayList<String> employee;

    public Employees(){
        this.employee = new ArrayList<String>();
    }

    public Employees(ArrayList<String> employees){
        this.employee = employees;
    }

    public void loadData(){
        this.employee.add("Employee1");
        this.employee.add("Employee2");
        this.employee.add("Employee3");
        this.employee.add("Employee4");
        this.employee.add("Employee5");
    }

    public ArrayList<String> getEmployeeList(){
        return this.employee;
    }

    public Employees clone() throws CloneNotSupportedException{
        ArrayList<String> temp = new ArrayList<String>();
        for (String s: this.getEmployeeList()){
            temp.add(s);
        }
        return new Employees(temp);
    }
}
