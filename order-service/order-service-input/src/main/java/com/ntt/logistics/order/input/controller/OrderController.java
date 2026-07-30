package com.ntt.logistics.order.input.controller;

import com.ntt.logistics.order.core.port.in.OrderUseCase;
import com.ntt.logistics.order.input.dtos.OrderResponse;
import com.ntt.logistics.order.input.mappers.OrderInputMapper;
import com.ntt.logistics.order.input.request.OrderRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/orders")
@Tag(name = "Orders", description = "Order management")
public class OrderController {
    private final OrderUseCase orderUseCase;

    public OrderController(OrderUseCase orderUseCase) {
        this.orderUseCase = orderUseCase;
    }

    @PostMapping
    @Operation(summary = "Create a new order")
    public ResponseEntity<OrderResponse> createOrder(@Valid @RequestBody OrderRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(OrderInputMapper.toResponse(orderUseCase.createOrder(OrderInputMapper.toDomain(request))));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get order by ID")
    public ResponseEntity<OrderResponse> getOrder(@PathVariable UUID id) {
        return orderUseCase.getOrder(id)
            .map(order -> ResponseEntity.ok(OrderInputMapper.toResponse(order)))
            .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    @Operation(summary = "Get all orders")
    public ResponseEntity<List<OrderResponse>> getAllOrders() {
        List<OrderResponse> orders = orderUseCase.getAllOrders().stream()
            .map(OrderInputMapper::toResponse).toList();
        return ResponseEntity.ok(orders);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Cancel order (soft delete)")
    public ResponseEntity<OrderResponse> cancelOrder(@PathVariable UUID id) {
        return ResponseEntity.ok(OrderInputMapper.toResponse(orderUseCase.cancelOrder(id)));
    }
}
