
package com.get.configlab.controller;

import com.get.configlab.config.AppProperties;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class ConfigController {

    private final AppProperties properties;

    public ConfigController(AppProperties properties) {
        this.properties = properties;
    }

    @GetMapping("/config")
    public Map<String, Object> getConfig() {
        return Map.of(
                "application", properties.getName(),
                "environment", properties.getEnvironment(),
                "maxUsers", properties.getMaxUsers()
        );
    }

    @GetMapping("/health-check")
    public String healthCheck() {
        return "Application is running!";
    }
}
