package com.example.groooz.notificationservice.service;

import com.example.groooz.notificationservice.domain.Notification;
import com.example.groooz.notificationservice.repository.NotificationRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.UUID;

/**
 * Слушатель сообщений о создании заказа. Создаёт уведомление в базе данных.
 */
@Component
public class OrderCreatedListener {

    private static final Logger log = LoggerFactory.getLogger(OrderCreatedListener.class);
    private final NotificationRepository notificationRepository;

    public OrderCreatedListener(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    @RabbitListener(queues = "notification.order.created.queue")
    public void handleOrderCreated(OrderCreatedEvent event) {
        log.info("[Notification] Новое уведомление о заказе: {}", event);
        // Создаём объект уведомления и сохраняем его
        try {
            UUID orderId = UUID.fromString(event.orderId);
            String message = "Заказ создан: " + event.description;
            notificationRepository.save(new Notification(orderId, message));
        } catch (IllegalArgumentException ex) {
            log.error("Некорректный UUID заказа {}", event.orderId, ex);
        }
    }

    /**
     * DTO события, приходящего из Order Service.
     */
    public record OrderCreatedEvent(String orderId, String description) {
    }
}