package com.ntt.logistics.auth.core.business;

import com.ntt.logistics.auth.core.port.out.UserValidationPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class AuthServiceTest {
    @Mock UserValidationPort userValidationPort;
    AuthService authService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        authService = new AuthService(userValidationPort);
    }

    @Test
    void login_validCredentials_returnsToken() {
        when(userValidationPort.isValidUser("admin", "password")).thenReturn(true);
        String token = authService.login("admin", "password");
        assertNotNull(token);
        assertFalse(token.isBlank());
    }

    @Test
    void login_invalidCredentials_throwsException() {
        when(userValidationPort.isValidUser("bad", "creds")).thenReturn(false);
        assertThrows(IllegalArgumentException.class, () -> authService.login("bad", "creds"));
    }

    @Test
    void validateToken_validToken_returnsTrue() {
        when(userValidationPort.isValidUser("admin", "password")).thenReturn(true);
        String token = authService.login("admin", "password");
        assertTrue(authService.validateToken(token));
    }

    @Test
    void validateToken_invalidToken_returnsFalse() {
        assertFalse(authService.validateToken("invalid.token.here"));
    }
}

