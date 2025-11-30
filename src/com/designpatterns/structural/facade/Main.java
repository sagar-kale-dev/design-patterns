package com.designpatterns.structural.facade;

public class Main {
    public static void main(String[] args) {
        HelperFacade.generateReport(
                HelperFacade.DBType.MYSQL,
                HelperFacade.ReportType.PDF,
                "Employee"
        );

        HelperFacade.generateReport(
                HelperFacade.DBType.ORACLE,
                HelperFacade.ReportType.HTML,
                "Employee"
        );
    }
}
