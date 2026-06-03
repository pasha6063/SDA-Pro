package com.sdapro.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EnrichmentRabbitConfig {
    
    @Bean
    public Queue alertIngestedQueue() {
        return new Queue("alert.ingested.queue", true);
    }
    
    @Bean
    public Exchange alertEventsExchange() {
        return new DirectExchange("alert.events", true, false);
    }
    
    @Bean
    public Binding bindAlertIngestedQueue() {
        return BindingBuilder.bind(alertIngestedQueue())
                .to(alertEventsExchange())
                .with("alert.ingested");
    }
}
