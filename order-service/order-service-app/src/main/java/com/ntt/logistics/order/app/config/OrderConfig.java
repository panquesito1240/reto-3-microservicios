package com.ntt.logistics.order.app.config;

import com.ntt.logistics.order.core.business.OrderService;
import com.ntt.logistics.order.core.port.in.OrderUseCase;
import com.ntt.logistics.order.core.port.out.EventPublisherPort;
import com.ntt.logistics.order.core.port.out.FleetServicePort;
import com.ntt.logistics.order.core.port.out.OrderRepositoryPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OrderConfig {
    @Bean
    public OrderUseCase orderUseCase(OrderRepositoryPort repo, FleetServicePort fleet, EventPublisherPort events) {
        return new OrderService(repo, fleet, events);
    }
}
