package com.designpatterns.structural.facade;

import java.sql.Connection;

public class HelperFacade {
    public static void generateReport(DBType dbType, ReportType reportType, String tableName){
        Connection connection = null;
        switch (dbType) {
            case MYSQL :
                connection = MySQLHelper.getConnection();
                MySQLHelper mySQLHelper = new MySQLHelper();
                switch (reportType){
                    case PDF :
                        mySQLHelper.generateMySQLPdfReport(tableName, connection);
                        break;
                    case HTML:
                        mySQLHelper.generateMySQLHtmlReport(tableName,connection);
                        break;
                }
                break;
            case ORACLE:
                connection = OracleHelper.getConnection();
                OracleHelper oracleHelper = new OracleHelper();
                switch (reportType){
                    case PDF:
                        oracleHelper.generateOraclePdfReport(tableName,connection);
                        break;
                    case HTML:
                        oracleHelper.generateOracleHtmlReport(tableName,connection);
                        break;
                }
                break;
        }
    }

    public static enum DBType{
        MYSQL,
        ORACLE
    }

    public static enum ReportType{
        HTML,
        PDF
    }
}
