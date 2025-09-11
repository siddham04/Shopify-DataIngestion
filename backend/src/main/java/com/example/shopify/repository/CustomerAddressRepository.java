package com.example.shopify.repository;

import com.example.shopify.model.CustomerAddress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerAddressRepository extends JpaRepository<CustomerAddress, Long> {
    // Optional custom queries if needed
    // List<CustomerAddress> findByCustomerId(Long customerId);
}
