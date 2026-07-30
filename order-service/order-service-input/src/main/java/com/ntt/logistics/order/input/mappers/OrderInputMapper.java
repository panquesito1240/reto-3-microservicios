package com.ntt.logistics.order.input.mappers;

import com.ntt.logistics.order.core.model.Order;
import com.ntt.logistics.order.input.dtos.OrderResponse;
import com.ntt.logistics.order.input.request.OrderRequest;

public class OrderInputMapper {
    private OrderInputMapper() {}

    public static Order toDomain(OrderRequest request) {
        Order order = new Order();
        order.setOrigin(request.origin());
        order.setDestination(request.destination());
        order.setCustomer(request.customer());
        return order;
    }

    public static OrderResponse toResponse(Order order) {
        return OrderResponse.from(order);
    }
}
