package com.zincoid.user.config.mq;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;

@Deprecated
// @Configuration
public class TopicConfig {

    @Bean
    public TopicExchange topicExchange() {
        // return new TopicExchange("learn_microservice.topic");
        return ExchangeBuilder.topicExchange("learn_microservice.topic").build();
    }

    @Bean
    public Queue topicQueue1() {
        // return new Queue("topic.queue1");
        return QueueBuilder.durable("topic.queue1").build();
    }

    @Bean
    public Binding topicQueue1Binding(Queue topicQueue1, TopicExchange topicExchange) {
        return BindingBuilder.bind(topicQueue1).to(topicExchange).with("china.#");
    }

    @Bean
    public Queue topicQueue2() {
        // return new Queue("topic.queue2");
        return QueueBuilder.durable("topic.queue2").build();
    }

    @Bean
    public Binding topicQueue2Binding(Queue topicQueue2, TopicExchange topicExchange) {
        return BindingBuilder.bind(topicQueue2).to(topicExchange).with("#.news");
    }
}
