package com.sdapro.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AuditRabbitConfig {
    
    @Bean
    public Queue auditQueue() {
        return new Queue("audit.queue", true);
    }
    
    @Bean
    public Exchange alertEventsExchange() {
        return new DirectExchange("alert.events", true, false);
    }
    
    @Bean
    public Binding bindAuditQueue() {
        return BindingBuilder.bind(auditQueue())
                .to(alertEventsExchange())
                .with("*");
    }
}
