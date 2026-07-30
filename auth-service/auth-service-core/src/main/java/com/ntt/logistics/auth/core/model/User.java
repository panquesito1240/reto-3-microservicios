package com.ntt.logistics.auth.core.model;

public class User {
    private final String username;
    private final String role;
    public User(String username, String role) { this.username = username; this.role = role; }
    public String getUsername() { return username; }
    public String getRole() { return role; }
}
