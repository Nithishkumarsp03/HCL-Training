package com.example.solid.strategy;

import org.springframework.stereotype.Component;

@Component("upiPayment")
public class UpiPayment implements PaymentStrategy {

    @Override
    public void pay(double amount) {
        System.out.println("Paid ₹" + amount + " using UPI");
    }
}