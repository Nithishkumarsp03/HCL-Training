package com.example.solid.model;

public class Order {
    private final Long id;
    private final double amount;
    private final String email;

    public Order(Long id, double amount, String email) {
        this.id = id;
        this.amount = amount;
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public double getAmount() {
        return amount;
    }

    public String getEmail() {
        return email;
    }
}