package com.example.shopify.repository;

import com.example.shopify.model.ShopOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ShopOrderRepository extends JpaRepository<ShopOrder, Long> {
    // You can add custom queries if needed, e.g. find by order number or email
    // Optional<ShopOrder> findByOrderNumber(Long orderNumber);
}
