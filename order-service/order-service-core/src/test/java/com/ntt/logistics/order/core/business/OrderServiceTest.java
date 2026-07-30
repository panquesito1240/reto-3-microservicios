package com.ntt.logistics.order.core.business;

import com.ntt.logistics.order.core.constants.OrderStatus;
import com.ntt.logistics.order.core.exception.NoCouriersAvailableException;
import com.ntt.logistics.order.core.model.Order;
import com.ntt.logistics.order.core.port.out.EventPublisherPort;
import com.ntt.logistics.order.core.port.out.FleetServicePort;
import com.ntt.logistics.order.core.port.out.OrderRepositoryPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import java.util.Optional;
import java.util.UUID;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class OrderServiceTest {
    @Mock OrderRepositoryPort repository;
    @Mock FleetServicePort fleetService;
    @Mock EventPublisherPort eventPublisher;
    OrderService service;

    @BeforeEach void setUp() {
        MockitoAnnotations.openMocks(this);
        service = new OrderService(repository, fleetService, eventPublisher);
    }

    @Test
    void createOrder_withAvailableCouriers_savesAndPublishesEvent() {
        Order order = new Order(null, "A", "B", null, "Customer");
        Order saved = new Order(UUID.randomUUID(), "A", "B", OrderStatus.PENDING, "Customer");
        when(fleetService.hasAvailableCouriers()).thenReturn(true);
        when(repository.save(any())).thenReturn(saved);
        Order result = service.createOrder(order);
        assertEquals(OrderStatus.PENDING, result.getStatus());
        verify(eventPublisher).publishOrderAssignedEvent(saved);
    }

    @Test
    void createOrder_noCouriers_throwsException() {
        when(fleetService.hasAvailableCouriers()).thenReturn(false);
        assertThrows(NoCouriersAvailableException.class, () -> service.createOrder(new Order()));
        verifyNoInteractions(repository, eventPublisher);
    }

    @Test
    void cancelOrder_existingOrder_setsCancelledStatus() {
        UUID id = UUID.randomUUID();
        Order order = new Order(id, "A", "B", OrderStatus.PENDING, "Customer");
        when(repository.findById(id)).thenReturn(Optional.of(order));
        when(repository.save(any())).thenReturn(order);
        Order result = service.cancelOrder(id);
        assertEquals(OrderStatus.CANCELLED, result.getStatus());
        assertNotNull(result.getCancelledAt());
    }

    @Test
    void cancelOrder_notFound_throwsException() {
        UUID id = UUID.randomUUID();
        when(repository.findById(id)).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> service.cancelOrder(id));
    }
}
