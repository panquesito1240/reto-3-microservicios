package com.ntt.logistics.order.core.port.out;

import com.ntt.logistics.order.core.model.Order;

public interface EventPublisherPort {
    void publishOrderAssignedEvent(Order order);
}

