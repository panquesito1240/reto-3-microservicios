package com.ntt.logistics.fleet.input.listener;

import com.ntt.logistics.fleet.core.model.CourierStatus;
import com.ntt.logistics.fleet.core.port.in.CourierUseCase;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import java.util.Map;
import java.util.UUID;

@Component
public class OrderKafkaListener {
    private static final Logger log = LoggerFactory.getLogger(OrderKafkaListener.class);
    private final CourierUseCase courierUseCase;

    public OrderKafkaListener(CourierUseCase courierUseCase) {
        this.courierUseCase = courierUseCase;
    }

    @KafkaListener(topics = "order.assigned", groupId = "fleet-group")
    public void handleOrderAssigned(Map<String, Object> event) {
        try {
            String courierId = (String) event.get("courierId");
            if (courierId != null) {
                courierUseCase.changeStatus(UUID.fromString(courierId), CourierStatus.BUSY);
                log.info("Courier {} marked as BUSY", courierId);
            } else {
                courierUseCase.getAvailableCourier().ifPresent(courier -> {
                    courierUseCase.changeStatus(courier.getId(), CourierStatus.BUSY);
                    log.info("Courier {} marked as BUSY for new order", courier.getId());
                });
            }
        } catch (Exception e) {
            log.error("Error processing order.assigned event: {}", e.getMessage());
        }
    }
}
