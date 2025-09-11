package com.example.shopify.service;

import com.example.shopify.dto.CustomerDTO;
import com.example.shopify.dto.ShopifyCustomerResponse;
import com.example.shopify.model.Customer;
import com.example.shopify.model.CustomerAddress;
import com.example.shopify.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final RestTemplate restTemplate;

    public CustomerService(CustomerRepository customerRepository, RestTemplate restTemplate) {
        this.customerRepository = customerRepository;
        this.restTemplate = restTemplate;
    }

    @Value("${shopify.api.customers-url}")
    private String shopifyCustomersUrl;

    @Value("${shopify.api.token}")
    private String shopifyAccessToken;

    // Sync customers from Shopify and save to DB
    public void syncCustomers() {
        HttpHeaders headers = new HttpHeaders();
        headers.add("X-Shopify-Access-Token", shopifyAccessToken);
        HttpEntity<String> entity = new HttpEntity<>(headers);

        ResponseEntity<ShopifyCustomerResponse> response = restTemplate.exchange(
                shopifyCustomersUrl,
                HttpMethod.GET,
                entity,
                ShopifyCustomerResponse.class
        );

        ShopifyCustomerResponse shopifyResponse = response.getBody();
        if (shopifyResponse == null || shopifyResponse.getCustomers() == null) return;

        shopifyResponse.getCustomers().forEach(shopifyCustomer -> {
            Customer customer = new Customer();
            customer.setId(shopifyCustomer.getId());
            customer.setFirstName(shopifyCustomer.getFirstName());
            customer.setLastName(shopifyCustomer.getLastName());
            customer.setEmail(shopifyCustomer.getEmail());
            customer.setPhone(shopifyCustomer.getPhone());
            customer.setCurrency(shopifyCustomer.getCurrency());
            customer.setOrdersCount(shopifyCustomer.getOrdersCount());
            customer.setState(shopifyCustomer.getState());

            // Default address
            if (shopifyCustomer.getDefaultAddress() != null) {
                CustomerAddress address = new CustomerAddress();
                address.setId(shopifyCustomer.getDefaultAddress().getId());
                address.setFirstName(shopifyCustomer.getDefaultAddress().getFirstName());
                address.setLastName(shopifyCustomer.getDefaultAddress().getLastName());
                address.setAddress1(shopifyCustomer.getDefaultAddress().getAddress1());
                address.setAddress2(shopifyCustomer.getDefaultAddress().getAddress2());
                address.setCity(shopifyCustomer.getDefaultAddress().getCity());
                address.setProvince(shopifyCustomer.getDefaultAddress().getProvince());
                address.setCountry(shopifyCustomer.getDefaultAddress().getCountry());
                address.setZip(shopifyCustomer.getDefaultAddress().getZip());
                address.setPhone(shopifyCustomer.getDefaultAddress().getPhone());
                address.setIsDefault(true);

                customer.setDefaultAddress(address);
            }

            // Save customer
            customerRepository.save(customer);
        });
    }

    // Get all customers
    public List<CustomerDTO> getAllCustomers() {
        return customerRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // Get single customer
    public CustomerDTO getCustomerById(Long id) {
        return customerRepository.findById(id)
                .map(this::convertToDTO)
                .orElse(null);
    }

    // Convert entity to DTO
    private CustomerDTO convertToDTO(Customer customer) {
        CustomerDTO dto = new CustomerDTO();
        dto.setId(customer.getId());
        dto.setFirstName(customer.getFirstName());
        dto.setLastName(customer.getLastName());
        dto.setEmail(customer.getEmail());
        dto.setPhone(customer.getPhone());
        dto.setOrdersCount(customer.getOrdersCount());
        dto.setState(customer.getState());
        dto.setCurrency(customer.getCurrency());

        if (customer.getDefaultAddress() != null) {
            CustomerDTO.CustomerAddressDTO defaultAddressDTO = convertAddressToDTO(customer.getDefaultAddress());
            dto.setDefaultAddress(defaultAddressDTO);
        }

        return dto;
    }

    private CustomerDTO.CustomerAddressDTO convertAddressToDTO(CustomerAddress address) {
        CustomerDTO.CustomerAddressDTO dto = new CustomerDTO.CustomerAddressDTO();
        dto.setId(address.getId());
        dto.setFirstName(address.getFirstName());
        dto.setLastName(address.getLastName());
        dto.setCompany(address.getCompany());
        dto.setAddress1(address.getAddress1());
        dto.setAddress2(address.getAddress2());
        dto.setCity(address.getCity());
        dto.setProvince(address.getProvince());
        dto.setCountry(address.getCountry());
        dto.setZip(address.getZip());
        dto.setPhone(address.getPhone());
        dto.setIsDefault(address.getIsDefault());
        return dto;
    }
}
