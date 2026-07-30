package com.ntt.logistics.auth.app.config;

import com.ntt.logistics.auth.core.business.AuthService;
import com.ntt.logistics.auth.core.port.in.AuthUseCase;
import com.ntt.logistics.auth.core.port.out.UserValidationPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCaseConfig {

    @Bean
    public AuthUseCase authUseCase(UserValidationPort userValidationPort) {
        return new AuthService(userValidationPort);
    }
}
