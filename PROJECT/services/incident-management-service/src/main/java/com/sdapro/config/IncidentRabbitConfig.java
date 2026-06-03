package com.sdapro.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class IncidentRabbitConfig {
    
    @Bean
    public Queue alertEnrichedQueue() {
        return new Queue("alert.enriched.queue", true);
    }
    
    @Bean
    public Queue incidentCreatedQueue() {
        return new Queue("incident.created.queue", true);
    }
    
    @Bean
    public Exchange alertEventsExchange() {
        return new DirectExchange("alert.events", true, false);
    }
    
    @Bean
    public Binding bindAlertEnrichedQueue() {
        return BindingBuilder.bind(alertEnrichedQueue())
                .to(alertEventsExchange())
                .with("alert.enriched");
    }
    
    @Bean
    public Binding bindIncidentCreatedQueue() {
        return BindingBuilder.bind(incidentCreatedQueue())
                .to(alertEventsExchange())
                .with("incident.created");
    }
}
