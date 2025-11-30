package com.designpatterns.structural.facade;

import java.sql.Connection;

public class OracleHelper {
    public static Connection getConnection(){
        return null;
    }

    public void generateOracleHtmlReport(String tableName, Connection con){
        System.out.println("Oracle - "+tableName+" HTML Report");
    }

    public void generateOraclePdfReport(String tableName, Connection con){
        System.out.println("Oracle - "+tableName+" PDF Report");
    }
}
