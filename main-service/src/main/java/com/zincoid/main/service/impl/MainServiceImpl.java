package com.zincoid.main.service.impl;

import com.zincoid.api.client.UserClient;
import com.zincoid.main.config.HotProperties;
import com.zincoid.main.service.MainService;
import io.seata.spring.annotation.GlobalTransactional;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class MainServiceImpl implements MainService {

    private final HotProperties hotProperties;
    private final UserClient userClient;
    private final RabbitTemplate rabbitTemplate;

    @Override
    public String version() {
        return hotProperties.getVersion();
    }

    @Override
    @GlobalTransactional  // Seata 分布式事务管理
    public String _version() {
        return userClient.version();
    }

    @Override
    public void send() {
        // rabbitTemplate.convertAndSend("simple.queue","Hello, Spring AMQP!");

        // for (int i = 0; i < 50; i++) {
        //     rabbitTemplate.convertAndSend("work.queue","This is Message " + i);
        // }

        // rabbitTemplate.convertAndSend("learn_microservice.fanout", "","Hello, everyone!");

        // rabbitTemplate.convertAndSend("learn_microservice.direct", "red","Hello, red!");
        // rabbitTemplate.convertAndSend("learn_microservice.direct", "blue","Hello, blue!");
        // rabbitTemplate.convertAndSend("learn_microservice.direct", "yellow","Hello, yellow!");

        // rabbitTemplate.convertAndSend("learn_microservice.topic", "china.other","中国其他消息");
        // rabbitTemplate.convertAndSend("learn_microservice.topic", "china.news","中国新闻消息");
        // rabbitTemplate.convertAndSend("learn_microservice.topic", "other.news","其他新闻消息");

        Map<String,Object> map = new HashMap<>();
        map.put("name", "Zincoid");
        map.put("school", "DLUT");
        rabbitTemplate.convertAndSend("object.queue", map);
    }
}
