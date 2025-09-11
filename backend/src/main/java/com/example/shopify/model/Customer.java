package com.example.shopify.model;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.List;

@Entity
@Table(name = "customers")
public class Customer {

    @Id
    private Long id; // Shopify customer ID

    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private Integer ordersCount;
    private String state;
    private BigDecimal totalSpent;
    private Long lastOrderId;
    private Boolean verifiedEmail;
    private String currency;

    private ZonedDateTime createdAt;
    private ZonedDateTime updatedAt;

    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CustomerAddress> addresses;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "default_address_id")
    private CustomerAddress defaultAddress;

    // Getters and Setters

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public Integer getOrdersCount() { return ordersCount; }
    public void setOrdersCount(Integer ordersCount) { this.ordersCount = ordersCount; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public BigDecimal getTotalSpent() { return totalSpent; }
    public void setTotalSpent(BigDecimal totalSpent) { this.totalSpent = totalSpent; }

    public Long getLastOrderId() { return lastOrderId; }
    public void setLastOrderId(Long lastOrderId) { this.lastOrderId = lastOrderId; }

    public Boolean getVerifiedEmail() { return verifiedEmail; }
    public void setVerifiedEmail(Boolean verifiedEmail) { this.verifiedEmail = verifiedEmail; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    public ZonedDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(ZonedDateTime createdAt) { this.createdAt = createdAt; }

    public ZonedDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(ZonedDateTime updatedAt) { this.updatedAt = updatedAt; }

    public List<CustomerAddress> getAddresses() { return addresses; }
    public void setAddresses(List<CustomerAddress> addresses) { this.addresses = addresses; }

    public CustomerAddress getDefaultAddress() { return defaultAddress; }
    public void setDefaultAddress(CustomerAddress defaultAddress) { this.defaultAddress = defaultAddress; }
}
