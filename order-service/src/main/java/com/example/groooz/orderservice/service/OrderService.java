package com.example.groooz.orderservice.service;

import com.example.groooz.orderservice.domain.Order;
import com.example.groooz.orderservice.domain.OrderStatus;
import com.example.groooz.orderservice.repository.OrderRepository;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

/**
 * Сервисный слой для работы с заказами. Инкапсулирует бизнес-логику
 * и взаимодействие с брокером сообщений.
 */
@Service
@Transactional
public class OrderService {

    private final OrderRepository orderRepository;
    private final RabbitTemplate rabbitTemplate;
    private final TopicExchange orderExchange;

    /**
     * Routing key для уведомлений о создании заказа. Может быть задано в application.yml
     * через ключ app.messaging.orderCreatedRoutingKey.
     */
    private final String orderCreatedRoutingKey;

    public OrderService(OrderRepository orderRepository,
                        RabbitTemplate rabbitTemplate,
                        TopicExchange orderExchange,
                        @Value("${app.messaging.order-created-routing-key:order.created}") String orderCreatedRoutingKey) {
        this.orderRepository = orderRepository;
        this.rabbitTemplate = rabbitTemplate;
        this.orderExchange = orderExchange;
        this.orderCreatedRoutingKey = orderCreatedRoutingKey;
    }

    public List<Order> findAll() {
        return orderRepository.findAll();
    }

    public Order findById(UUID id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Order not found: " + id));
    }

    public Order createOrder(String description) {
        Order order = new Order(description, OrderStatus.CREATED);
        Order saved = orderRepository.save(order);
        // Отправляем событие о создании заказа в брокер сообщений
        rabbitTemplate.convertAndSend(orderExchange.getName(), orderCreatedRoutingKey,
                new OrderCreatedEvent(saved.getId(), saved.getDescription()));
        return saved;
    }

    /**
     * DTO для передачи событий о создании заказа через очередь.
     */
    public record OrderCreatedEvent(UUID orderId, String description) {
    }
}