package com.ntt.logistics.fleet.input.controller;

import com.ntt.logistics.fleet.core.model.Courier;
import com.ntt.logistics.fleet.core.port.in.CourierUseCase;
import com.ntt.logistics.fleet.input.dtos.CourierResponse;
import com.ntt.logistics.fleet.input.request.CourierRequest;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/fleet")
@Tag(name = "Fleet", description = "Courier fleet management")
public class CourierController {
    private final CourierUseCase courierUseCase;

    public CourierController(CourierUseCase courierUseCase) {
        this.courierUseCase = courierUseCase;
    }

    @GetMapping("/available")
    @Operation(summary = "Check if there are available couriers")
    public ResponseEntity<Boolean> hasAvailableCouriers() {
        return ResponseEntity.ok(courierUseCase.hasAvailableCouriers());
    }

    @GetMapping
    @Operation(summary = "Get all couriers and their status")
    public ResponseEntity<java.util.List<CourierResponse>> getAllCouriers() {
        java.util.List<CourierResponse> list = courierUseCase.findAll().stream()
            .map(CourierResponse::from).toList();
        return ResponseEntity.ok(list);
    }

    @PostMapping
    @Operation(summary = "Register a new courier")
    public ResponseEntity<CourierResponse> create(@RequestBody CourierRequest request) {
        Courier courier = new Courier(null, request.name(), null);
        Courier saved = courierUseCase.create(courier);
        return ResponseEntity.status(HttpStatus.CREATED).body(CourierResponse.from(saved));
    }
}
