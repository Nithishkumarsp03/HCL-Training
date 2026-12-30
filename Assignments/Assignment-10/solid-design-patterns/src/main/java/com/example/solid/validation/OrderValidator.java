package com.example.solid.validation;

import com.example.solid.model.Order;
import org.springframework.stereotype.Component;

@Component
public class OrderValidator {

    public void validate(Order order) {
        if (order == null || order.getAmount() <= 0) {
            throw new IllegalArgumentException("Invalid order amount");
        }

        if (order.getEmail() == null || !order.getEmail().contains("@")) {
            throw new IllegalArgumentException("Invalid email");
        }
    }
}