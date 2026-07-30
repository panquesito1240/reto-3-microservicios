package com.ntt.logistics.auth.input.controllers;

import com.ntt.logistics.auth.core.port.in.AuthUseCase;
import com.ntt.logistics.auth.input.dtos.TokenResponse;
import com.ntt.logistics.auth.input.request.LoginRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "Authentication", description = "JWT token management")
public class AuthController {
    private final AuthUseCase authUseCase;
    public AuthController(AuthUseCase authUseCase) { this.authUseCase = authUseCase; }

    @PostMapping("/login")
    @Operation(summary = "Login and obtain JWT token")
    public ResponseEntity<TokenResponse> login(@Valid @RequestBody LoginRequest request) {
        String token = authUseCase.login(request.username(), request.password());
        return ResponseEntity.ok(TokenResponse.bearer(token));
    }

    @GetMapping("/validate")
    @Operation(summary = "Validate a JWT token")
    public ResponseEntity<Boolean> validate(@RequestParam String token) {
        return ResponseEntity.ok(authUseCase.validateToken(token));
    }
}
