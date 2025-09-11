package com.example.shopify.service;

import com.example.shopify.dto.ShopifyOrderResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class OrderService {

    private final RestTemplate restTemplate;

    public OrderService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @Value("${shopify.api.orders-url}")
    private String shopifyOrdersUrl;

    @Value("${shopify.api.token}")
    private String shopifyAccessToken;

    public void syncOrders() {
        HttpHeaders headers = new HttpHeaders();
        headers.add("X-Shopify-Access-Token", shopifyAccessToken);
        HttpEntity<String> entity = new HttpEntity<>(headers);

        ResponseEntity<ShopifyOrderResponse> response = restTemplate.exchange(
                shopifyOrdersUrl,
                HttpMethod.GET,
                entity,
                ShopifyOrderResponse.class
        );

        ShopifyOrderResponse shopifyResponse = response.getBody();
        if (shopifyResponse == null || shopifyResponse.getOrders() == null) return;

        shopifyResponse.getOrders().forEach(order -> {
            System.out.println("Order #" + order.getName() + " by " + order.getEmail());
            order.getLine_items().forEach(item -> {
                System.out.println(" - Item: " + item.getTitle() + " x" + item.getQuantity());
            });
        });
    }
}
