package com.example.shopify.model;

import javax.persistence.*;

@Entity
@Table(name = "line_items")
public class LineItem {

    @Id
    private Long id; // Shopify line item ID

    private String title;
    private Integer quantity;
    private Double price;
    private Long productId;
    private Long variantId;
    private String vendor;

    @ManyToOne
    @JoinColumn(name = "order_id")
    private ShopOrder order;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public Long getProductId() { return productId; }
    public void setProductId(Long productId) { this.productId = productId; }

    public Long getVariantId() { return variantId; }
    public void setVariantId(Long variantId) { this.variantId = variantId; }

    public String getVendor() { return vendor; }
    public void setVendor(String vendor) { this.vendor = vendor; }

    public ShopOrder getOrder() { return order; }
    public void setOrder(ShopOrder order) { this.order = order; }
}
