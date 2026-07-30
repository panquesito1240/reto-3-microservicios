package com.ntt.logistics.order.core.business;

import com.ntt.logistics.order.core.constants.OrderStatus;
import com.ntt.logistics.order.core.exception.NoCouriersAvailableException;
import com.ntt.logistics.order.core.exception.OrderNotFoundException;
import com.ntt.logistics.order.core.model.Order;
import com.ntt.logistics.order.core.port.in.OrderUseCase;
import com.ntt.logistics.order.core.port.out.EventPublisherPort;
import com.ntt.logistics.order.core.port.out.FleetServicePort;
import com.ntt.logistics.order.core.port.out.OrderRepositoryPort;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class OrderService implements OrderUseCase {
    private final OrderRepositoryPort orderRepository;
    private final FleetServicePort fleetService;
    private final EventPublisherPort eventPublisher;

    public OrderService(OrderRepositoryPort orderRepository, FleetServicePort fleetService, EventPublisherPort eventPublisher) {
        this.orderRepository = orderRepository;
        this.fleetService = fleetService;
        this.eventPublisher = eventPublisher;
    }

    @Override
    public Order createOrder(Order order) {
        if (!fleetService.hasAvailableCouriers()) {
            throw new NoCouriersAvailableException("No couriers available for this order");
        }
        order.setStatus(OrderStatus.PENDING);
        Order saved = orderRepository.save(order);
        eventPublisher.publishOrderAssignedEvent(saved);
        return saved;
    }

    @Override
    public Optional<Order> getOrder(UUID id) {
        return orderRepository.findById(id);
    }

    @Override
    public Order cancelOrder(UUID id) {
        Order order = orderRepository.findById(id)
            .orElseThrow(() -> new OrderNotFoundException("Order not found: " + id));
        if (order.isCancelled()) {
            throw new IllegalStateException("Order is already cancelled");
        }
        order.setStatus(OrderStatus.CANCELLED);
        order.setCancelledAt(LocalDateTime.now());
        return orderRepository.save(order);
    }

    @Override
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
}
