package com.sdapro.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ResponseRabbitConfig {
    
    @Bean
    public Queue incidentCreatedQueue() {
        return new Queue("incident.created.queue", true);
    }
    
    @Bean
    public Queue responseExecutedQueue() {
        return new Queue("response.executed.queue", true);
    }
    
    @Bean
    public Exchange alertEventsExchange() {
        return new DirectExchange("alert.events", true, false);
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
}
