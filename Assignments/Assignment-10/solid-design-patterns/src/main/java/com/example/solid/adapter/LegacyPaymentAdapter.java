package com.example.solid.adapter;

import com.example.solid.strategy.PaymentStrategy;

public class LegacyPaymentAdapter implements PaymentStrategy {

    private final LegacyPaymentGateway legacyGateway;

    public LegacyPaymentAdapter(LegacyPaymentGateway legacyGateway) {
        this.legacyGateway = legacyGateway;
    }

    @Override
    public void pay(double amount) {
        legacyGateway.makePaymentInPaise((long) (amount * 100));
    }
}

class LegacyPaymentGateway {
    public void makePaymentInPaise(long amount) {
        System.out.println("Legacy payment: " + amount + " paise");
    }
}