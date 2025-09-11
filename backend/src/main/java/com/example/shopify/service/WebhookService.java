// package com.example.shopify.service;

// import java.io.IOException;

// import org.slf4j.Logger;
// import org.slf4j.LoggerFactory;
// import org.springframework.dao.DataAccessException;
// import org.springframework.stereotype.Service;

// import com.example.shopify.model.Order;
// import com.example.shopify.model.Store;
// import com.example.shopify.repository.OrderRepository;
// import com.example.shopify.repository.StoreRepository;
// import com.fasterxml.jackson.databind.ObjectMapper;

// @Service
// public class WebhookService {

//     private static final Logger logger = LoggerFactory.getLogger(WebhookService.class);

//     private final OrderRepository orderRepository;
//     private final StoreRepository storeRepository;
//     private final ObjectMapper objectMapper;

//     public WebhookService(OrderRepository orderRepository, StoreRepository storeRepository) {
//         this.orderRepository = orderRepository;
//         this.storeRepository = storeRepository;
//         this.objectMapper = new ObjectMapper();
//         this.objectMapper.findAndRegisterModules();
//     }

//     public void processOrderWebhook(String payload, String shopDomain) {
//         Store store = storeRepository.findByShopifyDomain(shopDomain)
//                 .orElseThrow(() -> new RuntimeException("Store not found for domain: " + shopDomain));

//         try {
//             // Deserialize JSON payload into Order
//             Order order = objectMapper.readValue(payload, Order.class);

//             // Associate the order with the store
//             order.setStore(store);

//             // Save the order
//             orderRepository.save(order);

//         } catch (IOException e) {
//             logger.error("JSON parsing error while processing order webhook for store: {}", shopDomain, e);
//         } catch (DataAccessException e) {
//             logger.error("Database access error while saving order for store: {}", shopDomain, e);
//         }
//     }
// }
