package com.ntt.logistics.fleet.app.config;

import com.ntt.logistics.fleet.core.business.CourierService;
import com.ntt.logistics.fleet.core.port.in.CourierUseCase;
import com.ntt.logistics.fleet.core.port.out.CourierRepositoryPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {
    @Bean
    public CourierUseCase courierUseCase(CourierRepositoryPort courierRepositoryPort) {
        return new CourierService(courierRepositoryPort);
    }
}
