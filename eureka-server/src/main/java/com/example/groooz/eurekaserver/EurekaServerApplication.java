package com.example.groooz.eurekaserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

/**
 * Приложение Eureka Server. Запускает сервер регистрации и делает доступными
 * страницы UI по адресу http://localhost:8761. Другие сервисы регистрируются и
 * получают информацию о друг друге через этот сервер.
 */
@SpringBootApplication
@EnableEurekaServer
public class EurekaServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(EurekaServerApplication.class, args);
    }
}