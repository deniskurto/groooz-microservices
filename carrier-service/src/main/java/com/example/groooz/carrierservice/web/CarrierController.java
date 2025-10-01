package com.example.groooz.carrierservice.web;

import com.example.groooz.carrierservice.domain.Carrier;
import com.example.groooz.carrierservice.service.CarrierService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

/**
 * REST‑контроллер для управления перевозчиками.
 */
@RestController
@RequestMapping("/carriers")
public class CarrierController {

    private final CarrierService carrierService;

    public CarrierController(CarrierService carrierService) {
        this.carrierService = carrierService;
    }

    @GetMapping
    public List<Carrier> getAll() {
        return carrierService.findAll();
    }

    @GetMapping("/{id}")
    public Carrier getById(@PathVariable UUID id) {
        return carrierService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Carrier createCarrier(@Valid @RequestBody CreateCarrierRequest request) {
        return carrierService.createCarrier(request.name(), request.capacity());
    }

    /**
     * DTO для запроса на создание перевозчика.
     */
    public record CreateCarrierRequest(@NotBlank String name, @Min(1) int capacity) {
    }
}