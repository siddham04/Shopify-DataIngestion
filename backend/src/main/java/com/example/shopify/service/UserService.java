package com.example.shopify.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.shopify.model.User;
import com.example.shopify.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    // SIGNUP
    public User registerUser(String name,String email, String rawPassword, String country, String storeUrl) throws Exception {
        if (userRepository.findByEmail(email).isPresent()) {
            throw new Exception("Email already registered!");
        }
        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(rawPassword));
        user.setRole("USER");
        user.setCountry(country);
        user.setStoreUrl(storeUrl);
        return userRepository.save(user);
    }

    // LOGIN
    public boolean loginUser(String email, String rawPassword) throws Exception {
        User user = userRepository.findByEmail(email)
                                  .orElseThrow(() -> new Exception("User not found!"));
        return passwordEncoder.matches(rawPassword, user.getPassword());
    }
}
