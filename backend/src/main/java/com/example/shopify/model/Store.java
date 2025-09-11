package com.example.shopify.model;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "stores")
public class Store {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    // Add Shopify domain field
    @Column(name = "shopify_domain", unique = true)
    private String shopifyDomain;

    @OneToMany(mappedBy = "store", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ShopOrder> orders;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getShopifyDomain() { return shopifyDomain; }
    public void setShopifyDomain(String shopifyDomain) { this.shopifyDomain = shopifyDomain; }

    public List<ShopOrder> getOrders() { return orders; }
    public void setOrders(List<ShopOrder> orders) { this.orders = orders; }
}