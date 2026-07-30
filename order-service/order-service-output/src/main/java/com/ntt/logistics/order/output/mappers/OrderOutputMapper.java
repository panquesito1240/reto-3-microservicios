package com.ntt.logistics.order.output.mappers;

import com.ntt.logistics.order.core.constants.OrderStatus;
import com.ntt.logistics.order.core.model.Order;
import com.ntt.logistics.order.output.database.entity.OrderEntity;

public class OrderOutputMapper {
    private OrderOutputMapper() {}

    public static OrderEntity toEntity(Order order) {
        OrderEntity e = new OrderEntity();
        e.setId(order.getId());
        e.setOrigin(order.getOrigin());
        e.setDestination(order.getDestination());
        e.setStatus(order.getStatus() != null ? order.getStatus().name() : OrderStatus.PENDING.name());
        e.setCustomer(order.getCustomer());
        e.setCancelledAt(order.getCancelledAt());
        return e;
    }

    public static Order toDomain(OrderEntity e) {
        Order o = new Order();
        o.setId(e.getId());
        o.setOrigin(e.getOrigin());
        o.setDestination(e.getDestination());
        o.setStatus(e.getStatus() != null ? OrderStatus.valueOf(e.getStatus()) : null);
        o.setCustomer(e.getCustomer());
        o.setCancelledAt(e.getCancelledAt());
        return o;
    }
}
