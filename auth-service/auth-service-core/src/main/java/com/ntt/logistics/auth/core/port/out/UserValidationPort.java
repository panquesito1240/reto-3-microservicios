package com.ntt.logistics.auth.core.port.out;

public interface UserValidationPort {
    boolean isValidUser(String username, String password);
}
