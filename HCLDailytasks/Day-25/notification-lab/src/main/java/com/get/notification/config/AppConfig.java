
package com.get.notification.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Clock;

@Configuration
public class AppConfig {

    @Bean
    public Clock applicationClock() {
        System.out.println("Creating Clock bean");
        return Clock.systemDefaultZone();
    }
}
