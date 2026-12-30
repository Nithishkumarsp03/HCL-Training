package com.example.solid.factory;

import com.example.solid.notification.NotificationService;
import com.example.solid.notification.EmailNotificationService;
import org.springframework.stereotype.Component;

@Component
public class NotificationFactory {

    private final EmailNotificationService emailService;

    public NotificationFactory(EmailNotificationService emailService) {
        this.emailService = emailService;
    }

    public NotificationService getNotification(String type) {
        if ("EMAIL".equalsIgnoreCase(type)) {
            return emailService;
        }
        throw new IllegalArgumentException("Unsupported notification type");
    }
}