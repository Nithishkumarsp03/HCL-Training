package com.example.solid.notification;

import org.springframework.stereotype.Component;

@Component
public class EmailService {

    public void send(String email, String message) {
        System.out.println("Email sent to: " + email);
    }
}