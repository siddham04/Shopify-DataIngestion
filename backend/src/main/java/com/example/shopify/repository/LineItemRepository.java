package com.example.shopify.repository;

import com.example.shopify.model.LineItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LineItemRepository extends JpaRepository<LineItem, Long> {
    // You can add custom queries here if needed
}
