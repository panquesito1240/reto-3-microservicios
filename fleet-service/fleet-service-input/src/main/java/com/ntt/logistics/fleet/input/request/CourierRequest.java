package com.ntt.logistics.fleet.input.request;

import jakarta.validation.constraints.NotBlank;
public record CourierRequest(@NotBlank(message = "Name is required") String name) {}
