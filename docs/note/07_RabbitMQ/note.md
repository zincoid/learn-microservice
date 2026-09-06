# RabbitMQ

## 01-04 MQ初识

![img.png](img.png)
![img_1.png](img_1.png)
![img_2.png](img_2.png)
![img_3.png](img_3.png)
![img_4.png](img_4.png)

## 05-07 MQ入门

![img_5.png](img_5.png)
![img_6.png](img_6.png)

## 08-16 Java客户端

### 1. 快速入门

![img_7.png](img_7.png)
![img_8.png](img_8.png)
![img_9.png](img_9.png)
![img_10.png](img_10.png)

### 2. WorkQueue

![img_11.png](img_11.png)
![img_12.png](img_12.png)

### 3. Fanout交换机

![img_13.png](img_13.png)

### 4. Direct交换机

![img_14.png](img_14.png)

### 5. Topic交换机

![img_15.png](img_15.png)

### 6. 声明队列和交换机

![img_16.png](img_16.png)
![img_17.png](img_17.png)
![img_18.png](img_18.png)

### 7. 消息转换器

![img_19.png](img_19.png)

# RabbitMQ Advanced

## 02-04 发送者可靠性

### 1. 发送者重连

![img_20.png](img_20.png)

### 2. 发送者确认

![img_21.png](img_21.png)
![img_22.png](img_22.png)
![img_23.png](img_23.png)
![img_24.png](img_24.png)

## 05-06 MQ可靠性

### 1. 数据持久化

- 消息非持久化特征：先存内存，上限时阻塞任务并写入磁盘；
- 消息持久化特征：同时存内存和磁盘。

![img_25.png](img_25.png)
![img_26.png](img_26.png)

### 2. Lazy Queue

- 懒队列特征：只存磁盘，消费时才加载到内存。

![img_27.png](img_27.png)
![img_28.png](img_28.png)
![img_29.png](img_29.png)

## 07-09 消费者可靠性

### 1. 消费者确认

![img_30.png](img_30.png)
![img_31.png](img_31.png)

### 2. 消费者失败重试

![img_32.png](img_32.png)
![img_33.png](img_33.png)
![img_34.png](img_34.png)

### 3. 业务幂等性

![img_35.png](img_35.png)

#### I. 唯一消息ID

![img_36.png](img_36.png)

#### II. 业务判断

![img_37.png](img_37.png)

## 10-13 延迟消息

### 1. 定义

![img_38.png](img_38.png)

### 2. 死信交换机

![img_39.png](img_39.png)

### 3. 延迟消息插件

![img_40.png](img_40.png)
![img_41.png](img_41.png)
![img_42.png](img_42.png)
