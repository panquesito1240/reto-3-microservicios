package com.ntt.logistics.order.output.database.entity;

import jakarta.persistence.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "orders")
@EntityListeners(AuditingEntityListener.class)
public class OrderEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private String origin;
    private String destination;
    private String status;
    private String customer;
    private LocalDateTime cancelledAt;

    @CreatedDate
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    private LocalDateTime updatedAt;

    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public String getOrigin() { return origin; }
    public void setOrigin(String o) { this.origin = o; }
    public String getDestination() { return destination; }
    public void setDestination(String d) { this.destination = d; }
    public String getStatus() { return status; }
    public void setStatus(String s) { this.status = s; }
    public String getCustomer() { return customer; }
    public void setCustomer(String c) { this.customer = c; }
    public LocalDateTime getCancelledAt() { return cancelledAt; }
    public void setCancelledAt(LocalDateTime t) { this.cancelledAt = t; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
}
