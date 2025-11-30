package com.designpatterns.structural.adapter;

public class PaypalAPI {
    public void sendPayment(String customerId, double money){
        System.out.println("Paypal payment for - "+customerId+" for amount - "+money);
    }
}
