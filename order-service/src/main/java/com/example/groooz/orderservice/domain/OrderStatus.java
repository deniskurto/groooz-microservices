package com.example.groooz.orderservice.domain;

/**
 * Перечисление возможных статусов заказа. В реальном проекте их может быть больше.
 */
public enum OrderStatus {
    CREATED,
    ASSIGNED,
    SHIPPED,
    DELIVERED,
    CANCELLED
}