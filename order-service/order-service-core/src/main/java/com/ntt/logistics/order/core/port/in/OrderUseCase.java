package com.ntt.logistics.order.core.port.in;

import com.ntt.logistics.order.core.model.Order;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface OrderUseCase {
    Order createOrder(Order order);
    Optional<Order> getOrder(UUID id);
    Order cancelOrder(UUID id);
    List<Order> getAllOrders();
}
