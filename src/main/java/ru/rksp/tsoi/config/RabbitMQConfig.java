package ru.rksp.tsoi.config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String QUEUE_NAME = "events.raw";

    @Bean
    public Queue eventsRawQueue() {
        return new Queue(QUEUE_NAME, true);
    }
}