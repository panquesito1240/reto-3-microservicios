package com.ntt.logistics.fleet.core.business;

import com.ntt.logistics.fleet.core.model.Courier;
import com.ntt.logistics.fleet.core.model.CourierStatus;
import com.ntt.logistics.fleet.core.port.in.CourierUseCase;
import com.ntt.logistics.fleet.core.port.out.CourierRepositoryPort;
import java.util.Optional;
import java.util.UUID;

public class CourierService implements CourierUseCase {
    private final CourierRepositoryPort repository;

    public CourierService(CourierRepositoryPort repository) {
        this.repository = repository;
    }

    @Override
    public boolean hasAvailableCouriers() {
        return repository.existsByStatus(CourierStatus.AVAILABLE);
    }

    @Override
    public Optional<Courier> getAvailableCourier() {
        return repository.findFirstByStatus(CourierStatus.AVAILABLE);
    }

    @Override
    public Courier changeStatus(UUID courierId, CourierStatus newStatus) {
        Courier courier = repository.findById(courierId)
            .orElseThrow(() -> new IllegalArgumentException("Courier not found: " + courierId));
        courier.setStatus(newStatus);
        return repository.save(courier);
    }

    @Override
    public Courier create(Courier courier) {
        courier.setStatus(CourierStatus.AVAILABLE);
        return repository.save(courier);
    }

    @Override
    public java.util.List<Courier> findAll() {
        return repository.findAll();
    }
}
