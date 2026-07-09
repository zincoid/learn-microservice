package com.zincoid.user.config.mq;

import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class NoBindingConfig {

    @Bean
    public Queue simpleQueue() {
        // return new Queue("simple.queue");
        return QueueBuilder.durable("simple.queue").build();
    }

    @Bean
    public Queue workQueue() {
        // return new Queue("work.queue");
        return QueueBuilder.durable("work.queue").build();
    }

    @Bean
    public Queue objectQueue() {
        // return new Queue("object.queue");
        return QueueBuilder.durable("object.queue").build();
    }
}
