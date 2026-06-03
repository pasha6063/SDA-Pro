package com.sdapro;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"com.sdapro", "com.sdapro.shared"})
public class AlertIngestionApplication {
    public static void main(String[] args) {
        SpringApplication.run(AlertIngestionApplication.class, args);
    }
}
