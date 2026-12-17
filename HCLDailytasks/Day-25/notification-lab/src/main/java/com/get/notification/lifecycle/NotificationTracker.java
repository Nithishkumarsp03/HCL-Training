
package com.get.notification.lifecycle;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class NotificationTracker {

    public NotificationTracker() {
        System.out.println("NotificationTracker constructor called");
    }

    @PostConstruct
    public void initialize() {
        System.out.println("NotificationTracker initialized");
    }

    @PreDestroy
    public void destroy() {
        System.out.println("NotificationTracker destroyed");
    }
}
