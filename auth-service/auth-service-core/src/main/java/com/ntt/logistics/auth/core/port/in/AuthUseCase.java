package com.ntt.logistics.auth.core.port.in;

public interface AuthUseCase {
    String login(String username, String password);
    boolean validateToken(String token);
}
