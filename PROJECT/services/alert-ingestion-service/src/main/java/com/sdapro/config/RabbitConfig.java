package com.sdapro.config;

import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Exchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {
    
    public static final String ALERT_EVENTS_EXCHANGE = "alert.events";
    
    @Bean
    public Exchange alertEventsExchange() {
        return new DirectExchange(ALERT_EVENTS_EXCHANGE, true, false);
    }
}
