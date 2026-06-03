package com.emall.systemservice.service.impl;

import com.emall.api.client.UserClient;
import com.emall.systemservice.config.HotProperties;
import com.emall.systemservice.service.TestService;
import io.seata.spring.annotation.GlobalTransactional;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class TestServiceImpl implements TestService
{
    private final HotProperties hotProperties;
    private final UserClient userClient;
    private final RabbitTemplate rabbitTemplate;

    @Override
    public String getVersion() {
        return hotProperties.getVersion();
    }

    @Override
    @GlobalTransactional  // Seata 分布式事务管理
    public String getUserVersion() {
        return userClient.getVersion();
    }

    @Override
    public void send() {
        // rabbitTemplate.convertAndSend("simple.queue","Hello, Spring AMQP!");

        // for (int i = 0; i < 50; i++) {
        //     rabbitTemplate.convertAndSend("work.queue","This is Message " + i);
        // }

        // rabbitTemplate.convertAndSend("hmall.fanout", "","Hello, everyone!");

        // rabbitTemplate.convertAndSend("hmall.direct", "red","Hello, red!");
        // rabbitTemplate.convertAndSend("hmall.direct", "blue","Hello, blue!");
        // rabbitTemplate.convertAndSend("hmall.direct", "yellow","Hello, yellow!");

        // rabbitTemplate.convertAndSend("hmall.topic", "china.other","中国其他消息");
        // rabbitTemplate.convertAndSend("hmall.topic", "china.news","中国新闻消息");
        // rabbitTemplate.convertAndSend("hmall.topic", "other.news","其他新闻消息");

        Map<String,Object> map = new HashMap<>();
        map.put("name", "Zincoid");
        map.put("school", "DLUT");
        rabbitTemplate.convertAndSend("object.queue", map);
    }
}
