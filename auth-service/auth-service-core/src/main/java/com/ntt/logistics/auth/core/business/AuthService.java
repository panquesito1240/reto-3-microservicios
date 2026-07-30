package com.ntt.logistics.auth.core.business;

import com.ntt.logistics.auth.core.constants.AuthConstants;
import com.ntt.logistics.auth.core.port.in.AuthUseCase;
import com.ntt.logistics.auth.core.port.out.UserValidationPort;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import java.security.Key;
import java.util.Date;

public class AuthService implements AuthUseCase {
    private final UserValidationPort userValidationPort;
    private final Key secretKey = Keys.secretKeyFor(SignatureAlgorithm.HS256);

    public AuthService(UserValidationPort userValidationPort) {
        this.userValidationPort = userValidationPort;
    }

    @Override
    public String login(String username, String password) {
        if (!userValidationPort.isValidUser(username, password)) {
            throw new IllegalArgumentException("Invalid username or password");
        }
        return Jwts.builder()
            .setSubject(username)
            .setIssuedAt(new Date())
            .setExpiration(new Date(System.currentTimeMillis() + AuthConstants.JWT_EXPIRATION_MS))
            .signWith(secretKey)
            .compact();
    }

    @Override
    public boolean validateToken(String token) {
        try {
            Jwts.parserBuilder().setSigningKey(secretKey).build().parseClaimsJws(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
