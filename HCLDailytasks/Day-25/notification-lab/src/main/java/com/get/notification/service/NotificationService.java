
package com.get.notification.service;

import com.get.notification.sender.NotificationSender;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    private final NotificationSender emailSender;
    private final NotificationSender smsSender;

    // Constructor injection
    public NotificationService(
            NotificationSender emailSender,
            @Qualifier("smsSender") NotificationSender smsSender) {

        this.emailSender = emailSender;
        this.smsSender = smsSender;
    }

    @PostConstruct
    public void initialize() {
        System.out.println("NotificationService initialized");
    }

    public void sendEmail(String message) {
        emailSender.send(message);
    }

    public void sendSms(String message) {
        smsSender.send(message);
    }

    @PreDestroy
    public void destroy() {
        System.out.println("NotificationService destroyed");
    }
}
