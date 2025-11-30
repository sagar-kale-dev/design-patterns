package com.designpatterns.structural.adapter;

public class Main {
    public static void main(String[] args) {
        PaypalAPI paypalAPI = new PaypalAPI();
        PaymentProcessor paymentProcessor = new PaypalAdapter(paypalAPI);
        paymentProcessor.pay("ASD112E22",120.56);
    }
}
