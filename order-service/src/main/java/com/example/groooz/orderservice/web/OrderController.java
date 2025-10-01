package com.example.groooz.orderservice.web;

import com.example.groooz.orderservice.domain.Order;
import com.example.groooz.orderservice.service.OrderService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

/**
 * REST‑контроллер для работы с заказами. Предоставляет простые CRUD‑операции
 * с данными, а также использует OrderService для создания заказов и отправки
 * сообщений в очередь.
 */
@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    public List<Order> getAll() {
        return orderService.findAll();
    }

    @GetMapping("/{id}")
    public Order getById(@PathVariable UUID id) {
        return orderService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Order createOrder(@Valid @RequestBody CreateOrderRequest request) {
        return orderService.createOrder(request.description());
    }

    /**
     * DTO для входящего запроса на создание заказа.
     */
    public record CreateOrderRequest(@NotBlank String description) {
    }
}