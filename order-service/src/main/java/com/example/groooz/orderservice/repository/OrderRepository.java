package com.example.groooz.orderservice.repository;

import com.example.groooz.orderservice.domain.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

/**
 * Репозиторий для работы с заказами. Spring Data автоматически создаёт
 * реализацию в рантайме.
 */
public interface OrderRepository extends JpaRepository<Order, UUID> {
}