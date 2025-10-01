package com.example.groooz.carrierservice.service;

import com.example.groooz.carrierservice.domain.Carrier;
import com.example.groooz.carrierservice.domain.CarrierStatus;
import com.example.groooz.carrierservice.repository.CarrierRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * Слушатель сообщений о создании заказов. При получении события пытается назначить
 * доступного перевозчика. В реальном приложении здесь могла бы происходить
 * интеграция с Order Service через REST или gRPC для обновления статуса заказа.
 */
@Component
public class OrderCreatedListener {

    private static final Logger log = LoggerFactory.getLogger(OrderCreatedListener.class);
    private final CarrierRepository carrierRepository;

    public OrderCreatedListener(CarrierRepository carrierRepository) {
        this.carrierRepository = carrierRepository;
    }

    @RabbitListener(queues = "order.created.queue")
    public void handleOrderCreated(OrderCreatedEvent event) {
        log.info("Получено событие о создании заказа: {}", event);
        // Ищем первого доступного перевозчика
        Optional<Carrier> freeCarrier = carrierRepository.findAll().stream()
                .filter(carrier -> carrier.getStatus() == CarrierStatus.AVAILABLE)
                .findFirst();
        freeCarrier.ifPresentOrElse(carrier -> {
            // В реальном приложении здесь произошла бы логика назначения заказа
            carrier.setStatus(CarrierStatus.BUSY);
            carrierRepository.save(carrier);
            log.info("Перевозчик {} назначен на заказ {}", carrier.getId(), event.orderId);
        }, () -> log.warn("Нет доступных перевозчиков для заказа {}", event.orderId));
    }

    /**
     * DTO события, приходящего из Order Service через RabbitMQ.
     */
    public record OrderCreatedEvent(String orderId, String description) {
    }
}