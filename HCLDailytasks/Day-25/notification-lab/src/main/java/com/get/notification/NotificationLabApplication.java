
package com.get.notification;

import com.get.notification.lifecycle.NotificationTracker;
import com.get.notification.service.NotificationService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class NotificationLabApplication implements CommandLineRunner {

    private final NotificationService notificationService;
    private final ConfigurableApplicationContext context;

    public NotificationLabApplication(
            NotificationService notificationService,
            ConfigurableApplicationContext context) {
        this.notificationService = notificationService;
        this.context = context;
    }

    public static void main(String[] args) {
        SpringApplication.run(NotificationLabApplication.class, args);
    }

    @Override
    public void run(String... args) {

        System.out.println("\n===== NOTIFICATION LAB =====");

        notificationService.sendEmail("Welcome to Spring IoC!");
        notificationService.sendSms("Your OTP is 123456");

        System.out.println("\n===== BEAN SCOPE DEMO =====");

        NotificationService service1 =
                context.getBean(NotificationService.class);

        NotificationService service2 =
                context.getBean(NotificationService.class);

        NotificationTracker tracker1 =
                context.getBean(NotificationTracker.class);

        NotificationTracker tracker2 =
                context.getBean(NotificationTracker.class);

        System.out.println("Singleton 1: "
                + System.identityHashCode(service1));

        System.out.println("Singleton 2: "
                + System.identityHashCode(service2));

        System.out.println("Prototype 1: "
                + System.identityHashCode(tracker1));

        System.out.println("Prototype 2: "
                + System.identityHashCode(tracker2));

        System.out.println("Same singleton: " + (service1 == service2));
        System.out.println("Different prototype: " + (tracker1 != tracker2));

        System.out.println("\n===== END OF DEMO =====");

        context.close();
    }
}
