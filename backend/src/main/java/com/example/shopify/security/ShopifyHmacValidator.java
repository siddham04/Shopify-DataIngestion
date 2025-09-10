package com.example.shopify.security;

import java.nio.charset.StandardCharsets;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class ShopifyHmacValidator {

    private static final Logger logger = LoggerFactory.getLogger(ShopifyHmacValidator.class);

    private static final String HMAC_SHA256 = "HmacSHA256";

    
    private String sharedSecret;

    public boolean validate(String hmacHeader, String requestBody) {
        if (hmacHeader == null || requestBody == null) {
            return false;
        }

        try {
            Mac mac = Mac.getInstance(HMAC_SHA256);
            SecretKeySpec secretKeySpec = new SecretKeySpec(sharedSecret.getBytes(StandardCharsets.UTF_8), HMAC_SHA256);
            mac.init(secretKeySpec);
            byte[] digest = mac.doFinal(requestBody.getBytes(StandardCharsets.UTF_8));
            String calculatedHmac = Base64.getEncoder().encodeToString(digest);
            return hmacHeader.equals(calculatedHmac);
        } catch (NoSuchAlgorithmException | InvalidKeyException e) {
            logger.error("Error validating Shopify HMAC", e);
            return false;
        }
    }
}
