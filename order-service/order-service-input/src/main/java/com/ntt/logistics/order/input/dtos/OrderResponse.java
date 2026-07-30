package com.ntt.logistics.order.input.dtos;

import com.ntt.logistics.order.core.model.Order;
import java.time.LocalDateTime;
import java.util.UUID;

public record OrderResponse(
    UUID id,
    String origin,
    String destination,
    String status,
    String customer,
    LocalDateTime cancelledAt
) {
    public static OrderResponse from(Order o) {
        return new OrderResponse(o.getId(), o.getOrigin(), o.getDestination(),
            o.getStatus() != null ? o.getStatus().name() : null,
            o.getCustomer(), o.getCancelledAt());
    }
}
