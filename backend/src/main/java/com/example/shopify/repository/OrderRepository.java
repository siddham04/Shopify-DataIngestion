package com.example.shopify.repository;

import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.shopify.model.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
    long countByStoreId(Long storeId);

    @Query("SELECT SUM(o.totalPrice) FROM Order o WHERE o.store.id = :storeId")
    BigDecimal findTotalRevenueByStoreId(Long storeId);

    List<Order> findByStoreIdAndCreatedAtBetween(Long storeId, ZonedDateTime start, ZonedDateTime end);
}