package com.ntt.logistics.fleet.output.database.repository;

import com.ntt.logistics.fleet.output.database.entity.CourierEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.UUID;

public interface CourierJpaRepository extends JpaRepository<CourierEntity, UUID> {
    Optional<CourierEntity> findFirstByStatus(String status);
    boolean existsByStatus(String status);
}
