package com.zincoid.main.service.impl;

import com.zincoid.main.service.MqService;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class MqServiceImpl implements MqService {

    private final RabbitTemplate rabbitTemplate;

    @Override
    public void send() {
        rabbitTemplate.convertAndSend("simple.queue","Hello, Spring AMQP!");
        for (int i = 0; i < 5; i++) rabbitTemplate.convertAndSend("work.queue", "This is Message " + i);
        rabbitTemplate.convertAndSend("learn_microservice.fanout", "","Hello, everyone!");
        rabbitTemplate.convertAndSend("learn_microservice.direct", "red","Hello, red!");
        rabbitTemplate.convertAndSend("learn_microservice.direct", "blue","Hello, blue!");
        rabbitTemplate.convertAndSend("learn_microservice.direct", "yellow","Hello, yellow!");
        rabbitTemplate.convertAndSend("learn_microservice.topic", "china.other","中国其他消息");
        rabbitTemplate.convertAndSend("learn_microservice.topic", "china.news","中国新闻消息");
        rabbitTemplate.convertAndSend("learn_microservice.topic", "other.news","其他新闻消息");
        rabbitTemplate.convertAndSend("object.queue", Map.of("name", "Zincoid", "school", "DLUT"));
    }
}
