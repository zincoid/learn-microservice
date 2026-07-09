package com.zincoid.user.config.mq;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;

@Deprecated
// @Configuration
public class DirectConfig {

    @Bean
    public DirectExchange directExchange() {
        // return new DirectExchange("learn_microservice.direct");
        return ExchangeBuilder.directExchange("learn_microservice.direct").build();
    }

    @Bean
    public Queue directQueue1() {
        // return new Queue("direct.queue1");
        return QueueBuilder.durable("direct.queue1").build();
    }

    @Bean
    public Binding directQueue1BindingRed(Queue directQueue1, DirectExchange directExchange) {
        return BindingBuilder.bind(directQueue1).to(directExchange).with("red");
    }

    @Bean
    public Binding directQueue1BindingBlue(Queue directQueue1, DirectExchange directExchange) {
        return BindingBuilder.bind(directQueue1).to(directExchange).with("blue");
    }

    @Bean
    public Queue directQueue2() {
        // return new Queue("direct.queue2");
        return QueueBuilder.durable("direct.queue2").build();
    }

    @Bean
    public Binding directQueue2BindingRed(Queue directQueue2, DirectExchange directExchange) {
        return BindingBuilder.bind(directQueue2).to(directExchange).with("red");
    }

    @Bean
    public Binding directQueue2BindingBlue(Queue directQueue2, DirectExchange directExchange) {
        return BindingBuilder.bind(directQueue2).to(directExchange).with("yellow");
    }
}
