package com.example.shopify.service;

import com.example.shopify.dto.ShopifyProductResponse;
import com.example.shopify.model.Product;
import com.example.shopify.model.ProductVariant;
import com.example.shopify.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final RestTemplate restTemplate;

    public ProductService(ProductRepository productRepository, RestTemplate restTemplate) {
        this.productRepository = productRepository;
        this.restTemplate = restTemplate;
    }

    @Value("${shopify.api.products-url}")
    private String shopifyProductsUrl;

    @Value("${shopify.api.token}")
    private String shopifyAccessToken;

    public void syncProducts(String tenantId) {
        HttpHeaders headers = new HttpHeaders();
        headers.add("X-Shopify-Access-Token", shopifyAccessToken);
        HttpEntity<String> entity = new HttpEntity<>(headers);

        var response = restTemplate.exchange(
                shopifyProductsUrl,
                HttpMethod.GET,
                entity,
                ShopifyProductResponse.class
        );

        ShopifyProductResponse shopifyResponse = response.getBody();
        if (shopifyResponse == null || shopifyResponse.getProducts() == null) return;

        List<Product> products = shopifyResponse.getProducts().stream()
                .map(p -> {
                    Product product = new Product();
                    product.setId(p.getId());
                    product.setTitle(p.getTitle());
                    product.setDescription(stripHtml(p.getBody_html()));
                    product.setVendor(p.getVendor());
                    product.setStatus(p.getStatus());
                    product.setHandle(p.getHandle());
                    product.setImageUrl(p.getImage() != null ? p.getImage().getSrc() : null);
                    product.setCreatedAt(p.getCreated_at());
                    product.setUpdatedAt(p.getUpdated_at());
                    product.setTenantId(tenantId);

                    // Map variants
                    List<ProductVariant> variants = p.getVariants().stream()
                            .map(v -> {
                                ProductVariant variant = new ProductVariant();
                                variant.setId(v.getId());
                                variant.setTitle(v.getTitle());
                                variant.setPrice(new BigDecimal(v.getPrice()));
                                variant.setInventoryQuantity(v.getInventory_quantity());
                                variant.setProduct(product);
                                return variant;
                            })
                            .collect(Collectors.toList());

                    product.setVariants(variants);
                    return product;
                })
                .collect(Collectors.toList());

        productRepository.saveAll(products);
    }

    private String stripHtml(String html) {
        return html != null ? html.replaceAll("<[^>]*>", "") : "";
    }
}
