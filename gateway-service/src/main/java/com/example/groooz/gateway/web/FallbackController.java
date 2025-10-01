package com.example.groooz.gateway.web;

import reactor.core.publisher.Mono;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Контроллер, возвращающий fallback-ответы для Circuit Breaker. Если один из
 * микросервисов недоступен, Gateway перенаправляет пользователя на эти
 * методы с заранее определённым сообщением.
 */
@RestController
public class FallbackController {

    @GetMapping("/fallback/orders")
    public Mono<String> ordersFallback() {
        return Mono.just("Order Service временно недоступен. Попробуйте позже.");
    }

    @GetMapping("/fallback/carriers")
    public Mono<String> carriersFallback() {
        return Mono.just("Carrier Service временно недоступен. Попробуйте позже.");
    }
}