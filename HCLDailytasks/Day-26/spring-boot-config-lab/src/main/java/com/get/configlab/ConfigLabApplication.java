
package com.get.configlab;

import com.get.configlab.config.AppProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication
@EnableConfigurationProperties(AppProperties.class)
public class ConfigLabApplication {

    public static void main(String[] args) {
        SpringApplication.run(ConfigLabApplication.class, args);
    }
}
