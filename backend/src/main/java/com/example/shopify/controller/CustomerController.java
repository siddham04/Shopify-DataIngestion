package com.example.shopify.controller;

import com.example.shopify.service.CustomerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping("/sync")
    public ResponseEntity<String> syncCustomers() {
        customerService.syncCustomers();
        return ResponseEntity.ok("Customers synced successfully!");
    }
}
