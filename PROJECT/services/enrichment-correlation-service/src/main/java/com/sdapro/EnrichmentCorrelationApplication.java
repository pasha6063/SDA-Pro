package com.sdapro;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"com.sdapro", "com.sdapro.shared"})
public class EnrichmentCorrelationApplication {
    public static void main(String[] args) {
        SpringApplication.run(EnrichmentCorrelationApplication.class, args);
    }
}
