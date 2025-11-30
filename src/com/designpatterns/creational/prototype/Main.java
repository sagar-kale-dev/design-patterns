package com.designpatterns.creational.prototype;

public class Main {
    public static void main(String[] args) throws CloneNotSupportedException {
        Employees employees = new Employees();
        employees.loadData();

        Employees employees1 = employees.clone();

        System.out.println(employees1.getEmployeeList());
    }
}
