package com.example.shopify.dto;

import java.time.ZonedDateTime;
import java.util.List;

public class ShopifyProductResponse {
    private List<ProductDTO> products;

    public static class ProductDTO {
        private Long id;
        private String title;
        private String body_html;
        private String vendor;
        private String status;
        private String handle;
        private ZonedDateTime created_at;
        private ZonedDateTime updated_at;
        private List<VariantDTO> variants;
        private ImageDTO image;

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getBody_html() {
            return body_html;
        }

        public void setBody_html(String body_html) {
            this.body_html = body_html;
        }

        public String getVendor() {
            return vendor;
        }

        public void setVendor(String vendor) {
            this.vendor = vendor;
        }

        public String getStatus() {
            return status;
        }

        public void setStatus(String status) {
            this.status = status;
        }

        public String getHandle() {
            return handle;
        }

        public void setHandle(String handle) {
            this.handle = handle;
        }

        public ZonedDateTime getCreated_at() {
            return created_at;
        }

        public void setCreated_at(ZonedDateTime created_at) {
            this.created_at = created_at;
        }

        public ZonedDateTime getUpdated_at() {
            return updated_at;
        }

        public void setUpdated_at(ZonedDateTime updated_at) {
            this.updated_at = updated_at;
        }

        public List<VariantDTO> getVariants() {
            return variants;
        }

        public void setVariants(List<VariantDTO> variants) {
            this.variants = variants;
        }

        public ImageDTO getImage() {
            return image;
        }

        public void setImage(ImageDTO image) {
            this.image = image;
        }
    }

    public static class VariantDTO {
        private Long id;
        private String title;
        private String price;
        private Integer inventory_quantity;

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getTitle() {
            return title;
        }

        public void setTitle(String title) {
            this.title = title;
        }

        public String getPrice() {
            return price;
        }

        public void setPrice(String price) {
            this.price = price;
        }

        public Integer getInventory_quantity() {
            return inventory_quantity;
        }

        public void setInventory_quantity(Integer inventory_quantity) {
            this.inventory_quantity = inventory_quantity;
        }
    }

    public static class ImageDTO {
        private String src;

        public String getSrc() {
            return src;
        }

        public void setSrc(String src) {
            this.src = src;
        }
    }

    public List<ProductDTO> getProducts() {
        return products;
    }

    public void setProducts(List<ProductDTO> products) {
        this.products = products;
    }
}
