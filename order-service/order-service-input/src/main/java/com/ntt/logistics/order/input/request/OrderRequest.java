package com.ntt.logistics.order.input.request;

import jakarta.validation.constraints.NotBlank;

public record OrderRequest(
    @NotBlank(message = "Origin is required") String origin,
    @NotBlank(message = "Destination is required") String destination,
    @NotBlank(message = "Customer is required") String customer
) {}
