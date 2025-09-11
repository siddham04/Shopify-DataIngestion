package com.example.shopify.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.shopify.service.ShopifyService;

@RestController
public class ShopifyController {

    private final ShopifyService shopifyService;

    public ShopifyController(ShopifyService shopifyService) {
        this.shopifyService = shopifyService;
    }

    // GET /shopify/products → fetch products from Shopify API
    @GetMapping("/shopify/products")
    public String getProducts() {
        return shopifyService.fetchProducts();
    }

    @GetMapping("/shopify/orders")
    public String getOrders() {
        return shopifyService.fetchOrders();
    }

    @GetMapping("/shopify/customers")
    public String getCustomers() {
        return shopifyService.fetchCustomers();
    }
}