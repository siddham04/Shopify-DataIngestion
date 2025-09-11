package com.example.shopify.dto;

import java.util.List;

public class ShopifyCustomerResponse {
    private List<CustomerDTO> customers;

    public List<CustomerDTO> getCustomers() {
        return customers;
    }

    public void setCustomers(List<CustomerDTO> customers) {
        this.customers = customers;
    }

    public static class CustomerDTO {
        private Long id;
        private String createdAt;
        private String updatedAt;
        private String firstName;
        private String lastName;
        private Integer ordersCount;
        private String state;
        private String totalSpent;
        private Long lastOrderId;
        private String note;
        private Boolean verifiedEmail;
        private String multipassIdentifier;
        private Boolean taxExempt;
        private String tags;
        private String lastOrderName;
        private String email;
        private String phone;
        private String currency;
        private List<CustomerAddressDTO> addresses;
        private CustomerAddressDTO defaultAddress;

        public Long getId() { return id; }
        public void setId(Long id) { this.id = id; }

        public String getCreatedAt() { return createdAt; }
        public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }

        public String getUpdatedAt() { return updatedAt; }
        public void setUpdatedAt(String updatedAt) { this.updatedAt = updatedAt; }

        public String getFirstName() { return firstName; }
        public void setFirstName(String firstName) { this.firstName = firstName; }

        public String getLastName() { return lastName; }
        public void setLastName(String lastName) { this.lastName = lastName; }

        public Integer getOrdersCount() { return ordersCount; }
        public void setOrdersCount(Integer ordersCount) { this.ordersCount = ordersCount; }

        public String getState() { return state; }
        public void setState(String state) { this.state = state; }

        public String getTotalSpent() { return totalSpent; }
        public void setTotalSpent(String totalSpent) { this.totalSpent = totalSpent; }

        public Long getLastOrderId() { return lastOrderId; }
        public void setLastOrderId(Long lastOrderId) { this.lastOrderId = lastOrderId; }

        public String getNote() { return note; }
        public void setNote(String note) { this.note = note; }

        public Boolean getVerifiedEmail() { return verifiedEmail; }
        public void setVerifiedEmail(Boolean verifiedEmail) { this.verifiedEmail = verifiedEmail; }

        public String getMultipassIdentifier() { return multipassIdentifier; }
        public void setMultipassIdentifier(String multipassIdentifier) { this.multipassIdentifier = multipassIdentifier; }

        public Boolean getTaxExempt() { return taxExempt; }
        public void setTaxExempt(Boolean taxExempt) { this.taxExempt = taxExempt; }

        public String getTags() { return tags; }
        public void setTags(String tags) { this.tags = tags; }

        public String getLastOrderName() { return lastOrderName; }
        public void setLastOrderName(String lastOrderName) { this.lastOrderName = lastOrderName; }

        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }

        public String getPhone() { return phone; }
        public void setPhone(String phone) { this.phone = phone; }

        public String getCurrency() { return currency; }
        public void setCurrency(String currency) { this.currency = currency; }

        public List<CustomerAddressDTO> getAddresses() { return addresses; }
        public void setAddresses(List<CustomerAddressDTO> addresses) { this.addresses = addresses; }

        public CustomerAddressDTO getDefaultAddress() { return defaultAddress; }
        public void setDefaultAddress(CustomerAddressDTO defaultAddress) { this.defaultAddress = defaultAddress; }

        public static class CustomerAddressDTO {
            private Long id;
            private Long customerId;
            private String firstName;
            private String lastName;
            private String company;
            private String address1;
            private String address2;
            private String city;
            private String province;
            private String country;
            private String zip;
            private String phone;
            private String name;
            private Boolean isDefault;

            public Long getId() { return id; }
            public void setId(Long id) { this.id = id; }

            public Long getCustomerId() { return customerId; }
            public void setCustomerId(Long customerId) { this.customerId = customerId; }

            public String getFirstName() { return firstName; }
            public void setFirstName(String firstName) { this.firstName = firstName; }

            public String getLastName() { return lastName; }
            public void setLastName(String lastName) { this.lastName = lastName; }

            public String getCompany() { return company; }
            public void setCompany(String company) { this.company = company; }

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

            public String getName() { return name; }
            public void setName(String name) { this.name = name; }

            public Boolean getIsDefault() { return isDefault; }
            public void setIsDefault(Boolean isDefault) { this.isDefault = isDefault; }
        }
    }
}
