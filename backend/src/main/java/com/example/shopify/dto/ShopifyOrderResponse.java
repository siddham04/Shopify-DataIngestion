package com.example.shopify.dto;

import java.util.List;

public class ShopifyOrderResponse {

    private List<OrderDTO> orders;

    public List<OrderDTO> getOrders() {
        return orders;
    }

    public void setOrders(List<OrderDTO> orders) {
        this.orders = orders;
    }

    public static class OrderDTO {
        private Long id;
        private String name;
        private String email;
        private String currency;
        private String financial_status;
        private String fulfillment_status;
        private String processed_at;
        private CustomerDTO customer;
        private BillingAddressDTO billing_address;
        private ShippingAddressDTO shipping_address;
        private List<LineItemDTO> line_items;
        private List<TaxLineDTO> tax_lines;
        private List<String> payment_gateway_names;

        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }

        public String getCurrency() { return currency; }
        public void setCurrency(String currency) { this.currency = currency; }

        public String getFinancial_status() { return financial_status; }
        public void setFinancial_status(String financial_status) { this.financial_status = financial_status; }

        public String getFulfillment_status() { return fulfillment_status; }
        public void setFulfillment_status(String fulfillment_status) { this.fulfillment_status = fulfillment_status; }

        public String getProcessed_at() { return processed_at; }
        public void setProcessed_at(String processed_at) { this.processed_at = processed_at; }

        public CustomerDTO getCustomer() { return customer; }
        public void setCustomer(CustomerDTO customer) { this.customer = customer; }

        public BillingAddressDTO getBilling_address() { return billing_address; }
        public void setBilling_address(BillingAddressDTO billing_address) { this.billing_address = billing_address; }

        public ShippingAddressDTO getShipping_address() { return shipping_address; }
        public void setShipping_address(ShippingAddressDTO shipping_address) { this.shipping_address = shipping_address; }

        public List<LineItemDTO> getLine_items() { return line_items; }
        public void setLine_items(List<LineItemDTO> line_items) { this.line_items = line_items; }

        public List<TaxLineDTO> getTax_lines() { return tax_lines; }
        public void setTax_lines(List<TaxLineDTO> tax_lines) { this.tax_lines = tax_lines; }

        public List<String> getPayment_gateway_names() { return payment_gateway_names; }
        public void setPayment_gateway_names(List<String> payment_gateway_names) { this.payment_gateway_names = payment_gateway_names; }
    }

    public static class CustomerDTO {
        private Long id;
        private String first_name;
        private String last_name;
        private String email;
        private String phone;

        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }

        public String getFirst_name() { return first_name; }
        public void setFirst_name(String first_name) { this.first_name = first_name; }

        public String getLast_name() { return last_name; }
        public void setLast_name(String last_name) { this.last_name = last_name; }

        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }

        public String getPhone() { return phone; }
        public void setPhone(String phone) { this.phone = phone; }
    }

    public static class BillingAddressDTO {
        private String first_name;
        private String last_name;
        private String address1;
        private String address2;
        private String city;
        private String province;
        private String country;
        private String zip;
        private String phone;

        public String getFirst_name() { return first_name; }
        public void setFirst_name(String first_name) { this.first_name = first_name; }

        public String getLast_name() { return last_name; }
        public void setLast_name(String last_name) { this.last_name = last_name; }

        public String getAddress1() { return address1; }
        public void setAddress1(String address1) { this.address1 = address1; }

        public String getAddress2() { return address2; }
        public void setAddress2(String address2) { this.address2 = address2; }

        public String getCity() { return city; }
        public void setCity(String city) { this.city = city; }

        public String getProvince() { return province; }
        public void setProvince(String province) { this.province = province; }

        public String getCountry() { return country; }
        public void setCountry(String country) { this.country = country; }

        public String getZip() { return zip; }
        public void setZip(String zip) { this.zip = zip; }

        public String getPhone() { return phone; }
        public void setPhone(String phone) { this.phone = phone; }
    }

    public static class ShippingAddressDTO {
        private String first_name;
        private String last_name;
        private String address1;
        private String address2;
        private String city;
        private String province;
        private String country;
        private String zip;
        private String phone;

        public String getFirst_name() { return first_name; }
        public void setFirst_name(String first_name) { this.first_name = first_name; }

        public String getLast_name() { return last_name; }
        public void setLast_name(String last_name) { this.last_name = last_name; }

        public String getAddress1() { return address1; }
        public void setAddress1(String address1) { this.address1 = address1; }

        public String getAddress2() { return address2; }
        public void setAddress2(String address2) { this.address2 = address2; }

        public String getCity() { return city; }
        public void setCity(String city) { this.city = city; }

        public String getProvince() { return province; }
        public void setProvince(String province) { this.province = province; }

        public String getCountry() { return country; }
        public void setCountry(String country) { this.country = country; }

        public String getZip() { return zip; }
        public void setZip(String zip) { this.zip = zip; }

        public String getPhone() { return phone; }
        public void setPhone(String phone) { this.phone = phone; }
    }

    public static class LineItemDTO {
        private Long id;
        private String title;
        private Long product_id;
        private Long variant_id;
        private Integer quantity;
        private String price;
        private String sku;
        private String vendor;

        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }

        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }

        public Long getProduct_id() { return product_id; }
        public void setProduct_id(Long product_id) { this.product_id = product_id; }

        public Long getVariant_id() { return variant_id; }
        public void setVariant_id(Long variant_id) { this.variant_id = variant_id; }

        public Integer getQuantity() { return quantity; }
        public void setQuantity(Integer quantity) { this.quantity = quantity; }

        public String getPrice() { return price; }
        public void setPrice(String price) { this.price = price; }

        public String getSku() { return sku; }
        public void setSku(String sku) { this.sku = sku; }

        public String getVendor() { return vendor; }
        public void setVendor(String vendor) { this.vendor = vendor; }
    }

    public static class TaxLineDTO {
        private String title;
        private String price;
        private Double rate;

        public String getTitle() { return title; }
        public void setTitle(String title) { this.title = title; }

        public String getPrice() { return price; }
        public void setPrice(String price) { this.price = price; }

        public Double getRate() { return rate; }
        public void setRate(Double rate) { this.rate = rate; }
    }
}
