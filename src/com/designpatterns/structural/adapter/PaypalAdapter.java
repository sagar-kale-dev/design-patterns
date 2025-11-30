package com.designpatterns.structural.adapter;

public class PaypalAdapter implements PaymentProcessor{
    private PaypalAPI paypalAPI;

    PaypalAdapter(PaypalAPI paypalAPI){
        this.paypalAPI = paypalAPI;
    }

    @Override
    public void pay(String customerId, double amount) {
        this.paypalAPI.sendPayment(customerId,amount);
    }
}
