package com.ntt.logistics.fleet.core.business;

import com.ntt.logistics.fleet.core.model.Courier;
import com.ntt.logistics.fleet.core.model.CourierStatus;
import com.ntt.logistics.fleet.core.port.out.CourierRepositoryPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import java.util.Optional;
import java.util.UUID;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CourierServiceTest {
    @Mock CourierRepositoryPort repository;
    CourierService service;

    @BeforeEach void setUp() {
        MockitoAnnotations.openMocks(this);
        service = new CourierService(repository);
    }

    @Test
    void hasAvailableCouriers_whenAvailable_returnsTrue() {
        when(repository.existsByStatus(CourierStatus.AVAILABLE)).thenReturn(true);
        assertTrue(service.hasAvailableCouriers());
    }

    @Test
    void hasAvailableCouriers_whenNone_returnsFalse() {
        when(repository.existsByStatus(CourierStatus.AVAILABLE)).thenReturn(false);
        assertFalse(service.hasAvailableCouriers());
    }

    @Test
    void changeStatus_existingCourier_updatesStatus() {
        UUID id = UUID.randomUUID();
        Courier courier = new Courier(id, "John", CourierStatus.AVAILABLE);
        when(repository.findById(id)).thenReturn(Optional.of(courier));
        when(repository.save(any())).thenReturn(courier);
        Courier result = service.changeStatus(id, CourierStatus.BUSY);
        assertEquals(CourierStatus.BUSY, result.getStatus());
    }

    @Test
    void changeStatus_notFound_throwsException() {
        UUID id = UUID.randomUUID();
        when(repository.findById(id)).thenReturn(Optional.empty());
        assertThrows(IllegalArgumentException.class, () -> service.changeStatus(id, CourierStatus.BUSY));
    }
}
