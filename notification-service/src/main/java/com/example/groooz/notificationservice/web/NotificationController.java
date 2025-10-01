package com.example.groooz.notificationservice.web;

import com.example.groooz.notificationservice.domain.Notification;
import com.example.groooz.notificationservice.repository.NotificationRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

/**
 * REST‑контроллер для работы с уведомлениями. Позволяет получить все
 * уведомления или уведомления конкретного заказа.
 */
@RestController
@RequestMapping("/notifications")
public class NotificationController {
    private final NotificationRepository notificationRepository;

    public NotificationController(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    @GetMapping
    public List<Notification> getAllNotifications() {
        return notificationRepository.findAll();
    }

    @GetMapping("/order/{orderId}")
    public List<Notification> getByOrder(@PathVariable UUID orderId) {
        return notificationRepository.findAll()
                .stream()
                .filter(n -> n.getOrderId().equals(orderId))
                .toList();
    }
}