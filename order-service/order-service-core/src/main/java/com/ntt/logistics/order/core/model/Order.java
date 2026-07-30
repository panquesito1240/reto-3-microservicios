package com.ntt.logistics.order.core.model;

import java.time.LocalDateTime;
import java.util.UUID;
import com.ntt.logistics.order.core.constants.OrderStatus;

public class Order {
    private UUID id;
    private String origin;
    private String destination;
    private OrderStatus status;
    private String customer;
    private LocalDateTime cancelledAt;

    public Order() {}
    public Order(UUID id, String origin, String destination, OrderStatus status, String customer) {
        this.id = id; this.origin = origin; this.destination = destination;
        this.status = status; this.customer = customer;
    }

    public boolean isCancelled() { return OrderStatus.CANCELLED.equals(this.status); }

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public String getOrigin() { return origin; }
    public void setOrigin(String origin) { this.origin = origin; }
    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }
    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }
    public String getCustomer() { return customer; }
    public void setCustomer(String customer) { this.customer = customer; }
    public LocalDateTime getCancelledAt() { return cancelledAt; }
    public void setCancelledAt(LocalDateTime cancelledAt) { this.cancelledAt = cancelledAt; }
}
