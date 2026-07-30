package com.ntt.logistics.order.output.adapter;

import com.ntt.logistics.order.core.model.Order;
import com.ntt.logistics.order.core.port.out.EventPublisherPort;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class KafkaEventPublisherAdapter implements EventPublisherPort {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public KafkaEventPublisherAdapter(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Override
    public void publishOrderAssignedEvent(Order order) {
        java.util.Map<String, Object> event = new java.util.HashMap<>();
        event.put("orderId", String.valueOf(order.getId()));
        event.put("courierId", null);
        kafkaTemplate.send("order.assigned", String.valueOf(order.getId()), event);
    }
}

