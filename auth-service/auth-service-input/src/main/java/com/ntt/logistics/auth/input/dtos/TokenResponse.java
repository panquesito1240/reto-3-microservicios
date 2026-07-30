package com.ntt.logistics.auth.input.dtos;

public record TokenResponse(String token, String type, long expiresIn) {
    public static TokenResponse bearer(String token) {
        return new TokenResponse(token, "Bearer", 86400000L);
    }
}
