package com.sdapro.config;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConditionalOnProperty(name = "spring.jpa.enabled", havingValue = "false", matchIfMissing = true)
public class JpaDisableConfig {
    // JPA is disabled when spring.jpa.enabled is false
}

