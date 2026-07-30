package com.ntt.logistics.order.core.exception;

public class NoCouriersAvailableException extends RuntimeException {
    public NoCouriersAvailableException(String message) {
        super(message);
    }
}
