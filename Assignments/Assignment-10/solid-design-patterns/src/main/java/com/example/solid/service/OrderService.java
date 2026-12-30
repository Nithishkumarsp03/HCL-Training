package com.example.solid.service;

import com.example.solid.model.Order;
import com.example.solid.notification.NotificationService;
import com.example.solid.repository.OrderRepository;
import com.example.solid.strategy.PaymentStrategy;
import com.example.solid.validation.OrderValidator;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final OrderValidator validator;
    private final OrderRepository repository;
    private final NotificationService notificationService;
    private final PaymentStrategy paymentStrategy;

    public OrderService(
            OrderValidator validator,
            OrderRepository repository,
            NotificationService notificationService,
            @Qualifier("upiPayment") PaymentStrategy paymentStrategy) {
        this.validator = validator;
        this.repository = repository;
        this.notificationService = notificationService;
        this.paymentStrategy = paymentStrategy;
    }

    public void placeOrder(Order order) {
        validator.validate(order);
        paymentStrategy.pay(order.getAmount());
        repository.save(order);
        notificationService.notify(
                order.getEmail(), "Your order was placed successfully");
    }
}