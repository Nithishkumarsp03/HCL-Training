package com.example.solid.builder;

import com.example.solid.model.Order;

public class OrderBuilder {

    private Long id;
    private double amount;
    private String email;

    public OrderBuilder id(Long id) {
        this.id = id;
        return this;
    }

    public OrderBuilder amount(double amount) {
        this.amount = amount;
        return this;
    }

    public OrderBuilder email(String email) {
        this.email = email;
        return this;
    }

    public Order build() {
        return new Order(id, amount, email);
    }
}