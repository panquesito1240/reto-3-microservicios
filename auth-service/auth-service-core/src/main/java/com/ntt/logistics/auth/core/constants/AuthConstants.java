package com.ntt.logistics.auth.core.constants;

public final class AuthConstants {
    private AuthConstants() {}
    public static final long JWT_EXPIRATION_MS = 86400000L; // 24 hours
    public static final String TOKEN_PREFIX = "Bearer ";
    public static final String HEADER_STRING = "Authorization";
}
