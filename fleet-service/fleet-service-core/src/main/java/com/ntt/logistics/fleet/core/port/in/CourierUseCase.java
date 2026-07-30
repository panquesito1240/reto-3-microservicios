package com.ntt.logistics.fleet.core.port.in;

import com.ntt.logistics.fleet.core.model.Courier;
import com.ntt.logistics.fleet.core.model.CourierStatus;
import java.util.Optional;
import java.util.UUID;
import java.util.List;

public interface CourierUseCase {
    boolean hasAvailableCouriers();
    Optional<Courier> getAvailableCourier();
    Courier changeStatus(UUID courierId, CourierStatus newStatus);
    Courier create(Courier courier);
    List<Courier> findAll();
}
