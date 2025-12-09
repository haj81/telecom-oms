package com.telecom.oms.controller;

import com.telecom.oms.domain.entity.Request;
import com.telecom.oms.dto.request.OrderRequest;
import com.telecom.oms.dto.response.OrderResponse;
import com.telecom.oms.service.order.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/orders")
@Tag(name = "Order Management", description = "APIs for managing telecom orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    @Operation(summary = "Create a new order")
    public ResponseEntity<OrderResponse> createOrder(@Valid @RequestBody OrderRequest orderRequest) {
        OrderResponse response = orderService.createOrder(orderRequest);
        return ResponseEntity.accepted().body(response); 
    }

    @GetMapping("/{requestId}")
    @Operation(summary = "Get order details")
    public ResponseEntity<Request> getOrder(@PathVariable String requestId) {
        return ResponseEntity.ok(orderService.getOrder(requestId));
    }
}
