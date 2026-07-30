package com.ntt.logistics.fleet.output.adapter;

import com.ntt.logistics.fleet.core.model.Courier;
import com.ntt.logistics.fleet.core.model.CourierStatus;
import com.ntt.logistics.fleet.core.port.out.CourierRepositoryPort;
import com.ntt.logistics.fleet.output.database.entity.CourierEntity;
import com.ntt.logistics.fleet.output.database.repository.CourierJpaRepository;

import jakarta.transaction.Transactional;

import org.springframework.stereotype.Component;
import java.util.Optional;
import java.util.UUID;

@Component
public class CourierRepositoryAdapter implements CourierRepositoryPort {
    private final CourierJpaRepository repository;

    public CourierRepositoryAdapter(CourierJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional
    public Courier save(Courier courier) {
        CourierEntity entity = toEntity(courier);
        return toDomain(repository.save(entity));
    }

    @Override
    public Optional<Courier> findById(UUID id) {
        return repository.findById(id).map(this::toDomain);
    }

    @Override
    public Optional<Courier> findFirstByStatus(CourierStatus status) {
        return repository.findFirstByStatus(status.name()).map(this::toDomain);
    }

    @Override
    public boolean existsByStatus(CourierStatus status) {
        return repository.existsByStatus(status.name());
    }

    @Override
    public java.util.List<Courier> findAll() {
        return repository.findAll().stream().map(this::toDomain).toList();
    }

    private CourierEntity toEntity(Courier c) {
        CourierEntity e = new CourierEntity();
        e.setId(c.getId());
        e.setName(c.getName());
        e.setStatus(c.getStatus() != null ? c.getStatus().name() : CourierStatus.AVAILABLE.name());
        return e;
    }

    private Courier toDomain(CourierEntity e) {
        return new Courier(e.getId(), e.getName(), CourierStatus.valueOf(e.getStatus()));
    }
}
