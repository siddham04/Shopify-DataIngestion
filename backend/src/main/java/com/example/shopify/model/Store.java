package com.example.shopify.model;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "stores")
public class Store {

    @Id
    private Long id;

    private String shopifyDomain;

    private String accessToken; // For making API calls back to Shopify if needed

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getShopifyDomain() {
        return shopifyDomain;
    }

    public void setShopifyDomain(String shopifyDomain) {
        this.shopifyDomain = shopifyDomain;
    }

    public String getAccessToken() {
        return accessToken;
    }

    public void setAccessToken(String accessToken) {
        this.accessToken = accessToken;
    }
}
