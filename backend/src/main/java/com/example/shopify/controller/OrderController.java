package com.example.shopify.controller;

import com.example.shopify.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/sync")
    public ResponseEntity<String> syncOrders() {
        orderService.syncOrders();
        return ResponseEntity.ok("Orders synced successfully!");
    }
}
