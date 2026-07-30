package com.ntt.logistics.order.output.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "fleet-service", url = "${fleet.service.url:http://localhost:8081}")
public interface FleetClient {
    @GetMapping("/api/fleet/available")
    com.ntt.logistics.order.output.client.dto.FleetApiResponse<Boolean> hasAvailableCouriers();
}
