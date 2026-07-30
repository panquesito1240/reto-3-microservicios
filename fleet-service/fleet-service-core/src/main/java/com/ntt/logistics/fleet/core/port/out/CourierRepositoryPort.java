package com.ntt.logistics.fleet.core.port.out;

import com.ntt.logistics.fleet.core.model.Courier;
import com.ntt.logistics.fleet.core.model.CourierStatus;
import java.util.Optional;
import java.util.UUID;
import java.util.List;

public interface CourierRepositoryPort {
    Courier save(Courier courier);
    Optional<Courier> findById(UUID id);
    Optional<Courier> findFirstByStatus(CourierStatus status);
    boolean existsByStatus(CourierStatus status);
    List<Courier> findAll();
}
