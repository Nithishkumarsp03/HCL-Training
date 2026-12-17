
package com.get.notification.sender;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class EmailNotificationSender implements NotificationSender {

    @Override
    public void send(String message) {
        System.out.println("EMAIL SENT: " + message);
    }
}
