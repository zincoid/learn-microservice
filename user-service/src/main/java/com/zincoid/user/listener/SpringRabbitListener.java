package com.zincoid.user.listener;

import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.ExchangeTypes;
import org.springframework.amqp.rabbit.annotation.Exchange;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.QueueBinding;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.Map;

@Slf4j
@Component
public class SpringRabbitListener {

    // @RabbitListener(queues = "simple.queue")
    // private void listenSimpleQueue(String message) {
    //     log.info("[SpringRabbitListener] 监听到 simple.queue 的消息: {}", message);
    // }
    //
    // @RabbitListener(queues = "work.queue")
    // private void listenWorkQueue1(String message) {
    //     log.info("[SpringRabbitListener] 消费者1 监听到 work.queue 的消息: {}", message);
    // }
    //
    // @RabbitListener(queues = "work.queue")
    // private void listenWorkQueue2(String message) {
    //     log.info("[SpringRabbitListener] 消费者2 监听到 work.queue 的消息: {}", message);
    // }
    //
    // @RabbitListener(queues = "fanout.queue1")
    // private void listenFanoutQueue1(String message) {
    //     log.info("[SpringRabbitListener] 监听到 fanout.queue1 的消息: {}", message);
    // }
    //
    // @RabbitListener(queues = "fanout.queue2")
    // private void listenFanoutQueue2(String message) {
    //     log.info("[SpringRabbitListener] 监听到 fanout.queue2 的消息: {}", message);
    // }
    //
    // // @RabbitListener(queues = "direct.queue1")
    // // private void listenDirectQueue1(String message) {
    // //     log.info("[SpringRabbitListener] 监听到 direct.queue1 的消息: {}", message);
    // // }
    //
    // @RabbitListener(bindings = @QueueBinding(
    //         value = @Queue(name = "direct.queue1"),
    //         exchange = @Exchange(name = "learn_microservice.direct", type = ExchangeTypes.DIRECT),
    //         key = {"red", "blue"}
    // ))
    // private void listenDirectQueue1(String message) {
    //     log.info("[SpringRabbitListener] 监听到 direct.queue1 的消息: {}", message);
    // }
    //
    // // @RabbitListener(queues = "direct.queue2")
    // // private void listenDirectQueue2(String message) {
    // //     log.info("[SpringRabbitListener] 监听到 direct.queue2 的消息: {}", message);
    // // }
    //
    // @RabbitListener(bindings = @QueueBinding(
    //         value = @Queue(name = "direct.queue2", durable = "true"),
    //         exchange = @Exchange(name = "learn_microservice.direct", type = ExchangeTypes.DIRECT),
    //         key = {"red", "yellow"}
    // ))
    // private void listenDirectQueue2(String message) {
    //     log.info("[SpringRabbitListener] 监听到 direct.queue2 的消息: {}", message);
    // }
    //
    // @RabbitListener(queues = "topic.queue1")
    // private void listenTopicQueue1(String message) {
    //     log.info("[SpringRabbitListener] 监听到 topic.queue1 的消息 (china.#): {}", message);
    // }
    //
    // @RabbitListener(queues = "topic.queue2")
    // private void listenTopicQueue2(String message) {
    //     log.info("[SpringRabbitListener] 监听到 topic.queue2 的消息 (#.news): {}", message);
    // }
    //
    // @RabbitListener(queues = "object.queue")
    // private void listenObjectQueue(Map<String, Object> message) {
    //     log.info("[SpringRabbitListener] 监听到 object.queue 的消息: {}", message);
    // }
}
