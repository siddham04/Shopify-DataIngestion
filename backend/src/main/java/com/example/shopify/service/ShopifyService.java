package com.example.shopify.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ShopifyService {

    @Value("${shopify.api.url}")
    private String shopifyUrl;

    @Value("${shopify.api.token}")
    private String accessToken;

    private final RestTemplate restTemplate;

    public ShopifyService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public String fetchProducts() {
        HttpHeaders headers = new HttpHeaders();
        headers.set("X-Shopify-Access-Token", accessToken);
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<String> entity = new HttpEntity<>(headers);

        ResponseEntity<String> response = restTemplate.exchange(
                shopifyUrl,
                HttpMethod.GET,
                entity,
                String.class
        );

        return response.getBody();
    }
}
