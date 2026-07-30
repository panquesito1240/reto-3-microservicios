package com.ntt.logistics.fleet.input.dtos;

import com.ntt.logistics.fleet.core.model.Courier;
import java.util.UUID;

public record CourierResponse(UUID id, String name, String status) {
    public static CourierResponse from(Courier c) {
        return new CourierResponse(c.getId(), c.getName(), c.getStatus().name());
    }
}
