package com.example.shopify.repository;

import com.example.shopify.model.ShopOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.math.BigDecimal;
import java.time.ZonedDateTime;
import java.util.List;

public interface OrderRepository extends JpaRepository<ShopOrder, Long> {

    long countByStore_Id(Long storeId);

    @Query("SELECT SUM(o.totalPrice) FROM ShopOrder o WHERE o.store.id = :storeId")
    BigDecimal findTotalRevenueByStoreId(Long storeId);

    List<ShopOrder> findByStore_IdAndCreatedAtBetween(Long storeId, ZonedDateTime start, ZonedDateTime end);
}
