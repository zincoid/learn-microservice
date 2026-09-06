package com.zincoid.main.config.mq;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.context.annotation.Configuration;

@Slf4j
@Configuration
@RequiredArgsConstructor
public class MqConfig {

    private final RabbitTemplate rabbitTemplate;

    @PostConstruct
    public void configureRabbitTemplate() {  // 发送者确认： Return Callback
        rabbitTemplate.setReturnsCallback(returned -> {
            log.error("Return Callback from RabbitMQ...");
            log.error("Message: {}", returned.getMessage());
            log.error("Reply Code: {}", returned.getReplyCode());
            log.error("Reply Text: {}", returned.getReplyText());
            log.error("Exchange: {}", returned.getExchange());
            log.error("Routing Key: {}", returned.getRoutingKey());
        });
    }
}
