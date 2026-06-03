package com.sdapro.event_bus;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EventBusConfiguration {
    
    // Exchanges
    @Bean
    public DirectExchange alertEventsExchange() {
        return new DirectExchange("alert.events", true, false);
    }
    
    // Queues
    @Bean
    public Queue alertIngestedQueue() {
        return new Queue("alert.ingested.queue", true);
    }
    
    @Bean
    public Queue alertEnrichedQueue() {
        return new Queue("alert.enriched.queue", true);
    }
    
    @Bean
    public Queue incidentCreatedQueue() {
        return new Queue("incident.created.queue", true);
    }
    
    @Bean
    public Queue responseExecutedQueue() {
        return new Queue("response.executed.queue", true);
    }
    
    @Bean
    public Queue auditQueue() {
        return new Queue("audit.queue", true);
    }
    
    // Bindings
    @Bean
    public Binding bindAlertIngestedQueue() {
        return BindingBuilder.bind(alertIngestedQueue())
                .to(alertEventsExchange())
                .with("alert.ingested");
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
    
    @Bean
    public Binding bindResponseExecutedQueue() {
        return BindingBuilder.bind(responseExecutedQueue())
                .to(alertEventsExchange())
                .with("response.action.executed");
    }
    
    @Bean
    public Binding bindAuditQueue() {
        return BindingBuilder.bind(auditQueue())
                .to(alertEventsExchange())
                .with("*");
    }
}
