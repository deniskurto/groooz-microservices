package com.example.groooz.carrierservice.service;

import com.example.groooz.carrierservice.domain.Carrier;
import com.example.groooz.carrierservice.domain.CarrierStatus;
import com.example.groooz.carrierservice.repository.CarrierRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

/**
 * Сервис для работы с перевозчиками.
 */
@Service
@Transactional
public class CarrierService {

    private final CarrierRepository carrierRepository;

    public CarrierService(CarrierRepository carrierRepository) {
        this.carrierRepository = carrierRepository;
    }

    public List<Carrier> findAll() {
        return carrierRepository.findAll();
    }

    public Carrier findById(UUID id) {
        return carrierRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Carrier not found: " + id));
    }

    public Carrier createCarrier(String name, int capacity) {
        Carrier carrier = new Carrier(name, capacity, CarrierStatus.AVAILABLE);
        return carrierRepository.save(carrier);
    }
}