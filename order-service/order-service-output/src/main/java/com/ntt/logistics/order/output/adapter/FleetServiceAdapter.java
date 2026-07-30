package com.ntt.logistics.order.output.adapter;

import com.ntt.logistics.order.core.port.out.FleetServicePort;
import com.ntt.logistics.order.output.client.FleetClient;
import org.springframework.stereotype.Component;

@Component
public class FleetServiceAdapter implements FleetServicePort {

    private final FleetClient fleetClient;

    public FleetServiceAdapter(FleetClient fleetClient) {
        this.fleetClient = fleetClient;
    }

    @Override
    public boolean hasAvailableCouriers() {
        com.ntt.logistics.order.output.client.dto.FleetApiResponse<Boolean> response = fleetClient.hasAvailableCouriers();
        return response != null && Boolean.TRUE.equals(response.getData());
    }
}
