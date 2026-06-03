package com.sdapro.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class NotificationRabbitConfig {
    
    @Bean
    public Queue responseExecutedQueue() {
        return new Queue("response.executed.queue", true);
    }
    
    @Bean
    public Exchange alertEventsExchange() {
        return new DirectExchange("alert.events", true, false);
    }
    
    @Bean
    public Binding bindResponseExecutedQueue() {
        return BindingBuilder.bind(responseExecutedQueue())
                .to(alertEventsExchange())
                .with("response.action.executed");
    }
}
