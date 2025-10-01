package com.example.groooz.carrierservice.repository;

import com.example.groooz.carrierservice.domain.Carrier;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

/**
 * Репозиторий для сущности перевозчика.
 */
public interface CarrierRepository extends JpaRepository<Carrier, UUID> {
}