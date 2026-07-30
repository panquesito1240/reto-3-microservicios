package com.ntt.logistics.order.output.database.repository;

import com.ntt.logistics.order.output.database.entity.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface SpringDataOrderRepository extends JpaRepository<OrderEntity, UUID> {}
