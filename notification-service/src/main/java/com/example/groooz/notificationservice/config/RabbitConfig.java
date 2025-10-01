package com.example.groooz.notificationservice.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Конфигурация RabbitMQ для Notification Service. Подписываемся на события
 * создания заказа и публикуем собственную очередь для уведомлений.
 */
@Configuration
public class RabbitConfig {
    public static final String ORDER_EXCHANGE = "order.exchange";
    public static final String NOTIFICATION_ORDER_CREATED_QUEUE = "notification.order.created.queue";
    public static final String ORDER_CREATED_ROUTING_KEY = "order.created";

    @Bean
    public TopicExchange orderExchange() {
        return new TopicExchange(ORDER_EXCHANGE);
    }

    @Bean
    public Queue notificationOrderCreatedQueue() {
        return new Queue(NOTIFICATION_ORDER_CREATED_QUEUE, true);
    }

    @Bean
    public Binding notificationBinding(Queue notificationOrderCreatedQueue, TopicExchange orderExchange) {
        return BindingBuilder.bind(notificationOrderCreatedQueue).to(orderExchange).with(ORDER_CREATED_ROUTING_KEY);
    }
}