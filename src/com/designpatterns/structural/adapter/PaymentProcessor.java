package com.designpatterns.structural.adapter;

public interface PaymentProcessor {
    public void pay(String customerId, double amount);
}
