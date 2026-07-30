package com.ntt.logistics.fleet.core.model;

import java.util.UUID;

public class Courier {
    private UUID id;
    private String name;
    private CourierStatus status;

    public Courier() {}
    public Courier(UUID id, String name, CourierStatus status) {
        this.id = id; this.name = name; this.status = status;
    }
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public CourierStatus getStatus() { return status; }
    public void setStatus(CourierStatus status) { this.status = status; }
    public boolean isAvailable() { return CourierStatus.AVAILABLE.equals(this.status); }
}
