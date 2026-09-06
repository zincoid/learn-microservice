package com.zincoid.main.service.impl;

import com.zincoid.main.service.MqService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.core.MessageBuilder;
import org.springframework.amqp.core.MessageDeliveryMode;
import org.springframework.amqp.rabbit.connection.CorrelationData;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class MqServiceImpl implements MqService {

    private final RabbitTemplate rabbitTemplate;

    @Override
    public void send() {
        /* Basic Send */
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

        /* Advanced Send */
        /* 发送者可靠性测试 */
        CorrelationData cd = new CorrelationData(UUID.randomUUID().toString());
        cd.getFuture().whenComplete((confirm, ex) -> {
            if (ex != null) {
                log.error("Error occurred: {}", ex.getMessage());
            } else if (confirm.isAck()) {
                log.info("Message sent successfully!");
            } else {
                log.warn("Message sent failed: {}", confirm.getReason());
            }
        });  // Confirm Callback: 路由目标或交换机填错等等可触发 Nack
        rabbitTemplate.convertAndSend("learn_microservice.direct", "green", "发送者可靠性测试", cd);

        /* MQ 可靠性测试 */
        // Message message = MessageBuilder
        //         .withBody("MQ 可靠性测试".getBytes(StandardCharsets.UTF_8))
        //         .setDeliveryMode(MessageDeliveryMode.PERSISTENT)
        //         .build();
        // for (int i = 0; i < 100000; i++)
        //     rabbitTemplate.convertAndSend("simple.queue", message);

        /* 消费者可靠性测试 */
        rabbitTemplate.convertAndSend("simple.queue","消费者可靠性测试");
        rabbitTemplate.convertAndSend("simple.queue","消费者可靠性测试");
        rabbitTemplate.convertAndSend("simple.queue","消费者可靠性测试");

        /* 延迟消息测试 */
        rabbitTemplate.convertAndSend("normal.direct", "hi","延迟消息测试", message -> {
            message.getMessageProperties().setExpiration("10000");  // 死信交换机
            return message;
        });
        // rabbitTemplate.convertAndSend("delay.direct", "hi","延迟消息测试", message -> {
        //     message.getMessageProperties().setDelay(10000);  // 延迟交换机（需要插件）
        //     return message;
        // });
    }
}
