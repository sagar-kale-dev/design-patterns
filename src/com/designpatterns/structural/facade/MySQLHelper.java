package com.designpatterns.structural.facade;

import java.sql.Connection;

public class MySQLHelper {
    public static Connection getConnection(){
        return null;
    }

    public void generateMySQLHtmlReport(String tableName, Connection con){
        System.out.println("MYSQL - "+tableName+" HTML Report");
    }

    public void generateMySQLPdfReport(String tableName, Connection con){
        System.out.println("MYSQL - "+tableName+" PDF Report");
    }
}
