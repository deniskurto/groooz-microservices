package com.example.groooz.notificationservice.repository;

import com.example.groooz.notificationservice.domain.Notification;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

/**
 * Репозиторий для работы с уведомлениями.
 */
public interface NotificationRepository extends JpaRepository<Notification, UUID> {
}