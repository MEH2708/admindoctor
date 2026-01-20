package com.slot.admindoctor.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQInfraConfig {

    public static final String EXCHANGE = "slot.exchange";
    public static final String QUEUE = "slot.notification.queue";
    public static final String ROUTING_KEY = "slot.notification.key";

    @Bean
    public DirectExchange slotExchange() {
        return new DirectExchange(EXCHANGE);
    }

    @Bean
    public Queue slotQueue() {
        return QueueBuilder.durable(QUEUE).build();
    }

    @Bean
    public Binding slotBinding() {
        return BindingBuilder
                .bind(slotQueue())
                .to(slotExchange())
                .with(ROUTING_KEY);
    }
}
