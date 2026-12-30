package com.example.solid.notification;

import org.springframework.stereotype.Service;

@Service
public class EmailNotificationService implements NotificationService {

    private final EmailService emailService;

    public EmailNotificationService(EmailService emailService) {
        this.emailService = emailService;
    }

    @Override
    public void notify(String email, String message) {
        emailService.send(email, message);
    }
}