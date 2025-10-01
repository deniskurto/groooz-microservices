package com.example.groooz.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Точка входа API Gateway. Приложение использует Spring Cloud Gateway для маршрутизации
 * и имеет настроенный Circuit Breaker (Resilience4j) для повышения отказоустойчивости.
 */
@SpringBootApplication
public class GatewayServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(GatewayServiceApplication.class, args);
    }
}