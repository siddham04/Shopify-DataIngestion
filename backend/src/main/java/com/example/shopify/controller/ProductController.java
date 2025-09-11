package com.example.shopify.controller;

import com.example.shopify.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/sync")
    public ResponseEntity<String> syncProducts() {
        productService.syncProducts("xeno-dev-store");
        return ResponseEntity.ok("Products synced successfully!");
    }
}
