package com.fynxt.trading.controller;

import com.fynxt.trading.dto.request.PlaceOrderRequest;
import com.fynxt.trading.service.OrderService;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<Long> placeOrder(
            @Valid @RequestBody PlaceOrderRequest request
    ) {

        Long orderId = orderService.placeOrder(request);

        return ResponseEntity.ok(orderId);
    }

    @PostMapping("/{id}/fill")
    public ResponseEntity<Void> fillOrder(
            @PathVariable Long id
    ) {

        orderService.fillOrder(id);

        return ResponseEntity.ok().build();
    }

    @PostMapping("/{id}/cancel")
    public ResponseEntity<Void> cancelOrder(
            @PathVariable Long id
    ) {

        orderService.cancelOrder(id);

        return ResponseEntity.ok().build();
    }
}