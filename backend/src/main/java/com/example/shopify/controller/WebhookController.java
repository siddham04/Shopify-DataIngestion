// package com.example.shopify.controller;

// import org.springframework.http.HttpStatus;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.PostMapping;
// import org.springframework.web.bind.annotation.RequestBody;
// import org.springframework.web.bind.annotation.RequestHeader;
// import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.bind.annotation.RestController;

// import com.example.shopify.security.ShopifyHmacValidator;
// import com.example.shopify.service.WebhookService;

// @RestController
// @RequestMapping("/api/webhooks")
// public class WebhookController {

//     private final WebhookService webhookService;
//     private final ShopifyHmacValidator hmacValidator;

//     public WebhookController(WebhookService webhookService, ShopifyHmacValidator hmacValidator) {
//         this.webhookService = webhookService;
//         this.hmacValidator = hmacValidator;
//     }

//     // Example for Orders/Create webhook. Create similar endpoints for other events.
//     // Topics: orders/create, products/update, customers/create, etc.
//     @PostMapping("/orders/create")
//     public ResponseEntity<Void> handleOrderCreate(
//             @RequestBody String payload,
//             @RequestHeader("X-Shopify-Hmac-Sha256") String hmacHeader,
//             @RequestHeader("X-Shopify-Shop-Domain") String shopDomain,
//             @RequestHeader("X-Shopify-Topic") String topic) {

//         if (!hmacValidator.validate(hmacHeader, payload)) {
//             return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
//         }

//         // The payload is a JSON string. You'll need to parse it.
//         // For simplicity, I'm passing the string, but you should use DTOs.
//         webhookService.processOrderWebhook(payload, shopDomain);

//         return ResponseEntity.ok().build();
//     }
// }