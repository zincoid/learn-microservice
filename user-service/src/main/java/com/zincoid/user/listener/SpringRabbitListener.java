package com.zincoid.user.listener;

import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.ExchangeTypes;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.Exchange;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.QueueBinding;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.converter.MessageConversionException;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.Random;

@Slf4j
@Component
public class SpringRabbitListener {

    /** I. QuickStart */
    @RabbitListener(queues = "simple.queue")
    private void listenSimpleQueue(Message message) {
        log.info("[SpringRabbitListener] 监听到 simple.queue 的消息: id={}", message.getMessageProperties().getMessageId());
        log.info("[SpringRabbitListener] 监听到 simple.queue 的消息: content={}", new String(message.getBody()));
        if (new Random().nextInt() % 4 != 0) {
            throw new RuntimeException("消费者可靠性测试异常");  // nack
            // throw new MessageConversionException("消费者可靠性测试异常");  // reject
        }
    }

    /** II. WorkQueue */
    @RabbitListener(queues = "work.queue")
    private void listenWorkQueue1(String message) throws InterruptedException {
        log.info("[SpringRabbitListener] 消费者1 监听到 work.queue 的消息: {}", message);
        Thread.sleep(250);
    }
    @RabbitListener(queues = "work.queue")
    private void listenWorkQueue2(String message) throws InterruptedException {
        log.info("[SpringRabbitListener] 消费者2 监听到 work.queue 的消息: {}", message);
        Thread.sleep(1000);
    }

    /** III. Fanout */
    @RabbitListener(bindings = @QueueBinding(
            value = @Queue(name = "fanout.queue1"),
            exchange = @Exchange(name = "learn_microservice.fanout", type = ExchangeTypes.FANOUT)
    ))
    // @RabbitListener(queues = "fanout.queue1")
    private void listenFanoutQueue1(String message) {
        log.info("[SpringRabbitListener] 监听到 fanout.queue1 的消息: {}", message);
    }
    @RabbitListener(bindings = @QueueBinding(
            value = @Queue(name = "fanout.queue2"),
            exchange = @Exchange(name = "learn_microservice.fanout", type = ExchangeTypes.FANOUT)
    ))
    // @RabbitListener(queues = "fanout.queue2")
    private void listenFanoutQueue2(String message) {
        log.info("[SpringRabbitListener] 监听到 fanout.queue2 的消息: {}", message);
    }

    /** IV. Direct */
    @RabbitListener(bindings = @QueueBinding(
            value = @Queue(name = "direct.queue1"),
            exchange = @Exchange(name = "learn_microservice.direct", type = ExchangeTypes.DIRECT),
            key = {"red", "blue"}
    ))
    // @RabbitListener(queues = "direct.queue1")
    private void listenDirectQueue1(String message) {
        log.info("[SpringRabbitListener] 监听到 direct.queue1 的消息: {}", message);
    }
    @RabbitListener(bindings = @QueueBinding(
            value = @Queue(name = "direct.queue2", durable = "true"),
            exchange = @Exchange(name = "learn_microservice.direct", type = ExchangeTypes.DIRECT),
            key = {"red", "yellow"}
    ))
    // @RabbitListener(queues = "direct.queue2")
    private void listenDirectQueue2(String message) {
        log.info("[SpringRabbitListener] 监听到 direct.queue2 的消息: {}", message);
    }

    /** V. Topic */
    @RabbitListener(bindings = @QueueBinding(
            value = @Queue(name = "topic.queue1"),
            exchange = @Exchange(name = "learn_microservice.topic", type = ExchangeTypes.TOPIC),
            key = {"china.#"}
    ))
    // @RabbitListener(queues = "topic.queue1")
    private void listenTopicQueue1(String message) {
        log.info("[SpringRabbitListener] 监听到 topic.queue1 的消息 (china.#): {}", message);
    }
    @RabbitListener(bindings = @QueueBinding(
            value = @Queue(name = "topic.queue2"),
            exchange = @Exchange(name = "learn_microservice.topic", type = ExchangeTypes.TOPIC),
            key = {"#.news"}
    ))
    // @RabbitListener(queues = "topic.queue2")
    private void listenTopicQueue2(String message) {
        log.info("[SpringRabbitListener] 监听到 topic.queue2 的消息 (#.news): {}", message);
    }

    /** VI. Object */
    @RabbitListener(queues = "object.queue")
    private void listenObjectQueue(Map<String, Object> message) {
        log.info("[SpringRabbitListener] 监听到 object.queue 的消息: {}", message);
    }

    /** 延迟消息：死信交换机 */
    @RabbitListener(bindings = @QueueBinding(
            value = @Queue(name = "dlx.queue"),
            exchange = @Exchange(name = "dlx.direct", type = ExchangeTypes.DIRECT),
            key = {"hi"}
    ))
    private void listenDlxQueue(String message) {
        log.info("[SpringRabbitListener] 监听到 dlx.queue 的消息: {}", message);
    }

    // /** 延迟消息：延迟交换机（需要插件） */
    // @RabbitListener(bindings = @QueueBinding(
    //         value = @Queue(name = "delay.queue"),
    //         exchange = @Exchange(name = "delay.direct", delayed = "true", type = ExchangeTypes.DIRECT),
    //         key = {"hi"}
    // ))
    // private void listenDelayQueue(String message) {
    //     log.info("[SpringRabbitListener] 监听到 delay.queue 的消息: {}", message);
    // }
}
