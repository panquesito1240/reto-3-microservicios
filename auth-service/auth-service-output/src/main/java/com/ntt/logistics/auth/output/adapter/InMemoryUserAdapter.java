package com.ntt.logistics.auth.output.adapter;

import com.ntt.logistics.auth.core.port.out.UserValidationPort;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class InMemoryUserAdapter implements UserValidationPort {

    private final Map<String, String> users = new HashMap<>();

    public InMemoryUserAdapter() {
        users.put("admin", "admin123");
        users.put("user", "user123");
    }

    @Override
    public boolean isValidUser(String username, String password) {
        return users.containsKey(username) && users.get(username).equals(password);
    }
}
