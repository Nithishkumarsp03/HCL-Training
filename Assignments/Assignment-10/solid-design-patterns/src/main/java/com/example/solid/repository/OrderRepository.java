package com.example.solid.repository;

import com.example.solid.model.Order;
import org.springframework.stereotype.Repository;

@Repository
public class OrderRepository {

    public void save(Order order) {
        // Replace with actual database persistence
        System.out.println("Order saved: " + order.getId());
    }
}